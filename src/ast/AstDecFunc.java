package ast;

import types.*;
import symboltable.*;

public class AstDecFunc extends AstDec
{
	/*************************************************/
	/* returnType name ( params ) { body }           */
	/* params is null when there are no parameters   */
	/*************************************************/
	public AstType returnType;
	public String name;
	public AstParamList params;
	public AstStmtList body;

	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstDecFunc(AstType returnType, String name, AstParamList params, AstStmtList body, int lineNumber)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		System.out.format("====================== funcDec -> type ID( %s ) ( params ) { stmtList }\n", name);

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.returnType = returnType;
		this.name = name;
		this.params = params;
		this.body = body;
		this.lineNumber = lineNumber;
	}

	/*******************************************************/
	/* The printing message for a function dec AST node    */
	/*******************************************************/
	public void printMe()
	{
		System.out.format("AST NODE FUNC DEC( %s )\n", name);

		if (returnType != null) returnType.printMe();
		if (params     != null) params.printMe();
		if (body       != null) body.printMe();

		AstGraphviz.getInstance().logNode(
				serialNumber,
			String.format("FUNC\nDEC\n(%s)", name));

		if (returnType != null) AstGraphviz.getInstance().logEdge(serialNumber,returnType.serialNumber);
		if (params     != null) AstGraphviz.getInstance().logEdge(serialNumber,params.serialNumber);
		if (body       != null) AstGraphviz.getInstance().logEdge(serialNumber,body.serialNumber);
	}

	public Type semantMe()
	{
		Type t;
		Type returnType = null;
		TypeList type_list = null;

		/*******************/
		/* [0] return type */
		/*******************/
		returnType = SymbolTable.getInstance().find(this.returnType.name);
		if (returnType == null)
		{
			System.out.format(">> ERROR [%d:%d] non existing return type %s\n",6,6,returnType);				
		}
	
		/****************************/
		/* [1] Begin Function Scope */
		/****************************/
		SymbolTable.getInstance().beginScope();

		/***************************/
		/* [2] Semant Input Params */
		/***************************/
		for (AstParamList it = params; it  != null; it = it.tail)
		{
			t = SymbolTable.getInstance().find(it.head.type.name);
			if (t == null)
			{
				System.out.format(">> ERROR [%d:%d] non existing type %s\n",2,2,it.head.type.name);				
			}
			else
			{
				type_list = new TypeList(t,type_list);
				SymbolTable.getInstance().enter(it.head.name,t);
			}
		}

		/*******************/
		/* [3] Semant Body */
		/*******************/
		body.semantMe();

		/*****************/
		/* [4] End Scope */
		/*****************/
		SymbolTable.getInstance().endScope();

		/***************************************************/
		/* [5] Enter the Function Type to the Symbol Table */
		/***************************************************/
		SymbolTable.getInstance().enter(name,new TypeFunction(returnType,name,type_list));

		/************************************************************/
		/* [6] Return value is irrelevant for function declarations */
		/************************************************************/
		return null;		
	}
}
