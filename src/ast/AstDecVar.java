package ast;

import types.*;
import symboltable.*;

public class AstDecVar extends AstDec
{
	/*****************************************/
	/* type name [:= initValue] ;            */
	/* initValue may be null, an exp, or an  */
	/* AstExpNew (for "new T" / "new T[e]")  */
	/*****************************************/
	public AstType type;
	public String name;
	public AstExp initValue;

	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstDecVar(AstType type, String name, AstExp initValue, int lineNumber)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		if (initValue == null) System.out.format("====================== varDec -> type ID( %s ) SEMICOLON\n", name);
		if (initValue != null) System.out.format("====================== varDec -> type ID( %s ) ASSIGN exp SEMICOLON\n", name);

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.type = type;
		this.name = name;
		this.initValue = initValue;
		this.lineNumber = lineNumber;
	}

	/***************************************************/
	/* The printing message for a var dec AST node     */
	/***************************************************/
	public void printMe()
	{
		System.out.format("AST NODE VAR DEC( %s )\n", name);

		if (type      != null) type.printMe();
		if (initValue != null) initValue.printMe();

		AstGraphviz.getInstance().logNode(
				serialNumber,
			String.format("VAR\nDEC\n(%s)", name));

		if (type      != null) AstGraphviz.getInstance().logEdge(serialNumber,type.serialNumber);
		if (initValue != null) AstGraphviz.getInstance().logEdge(serialNumber,initValue.serialNumber);
	}

	public Type semantMe()
	{
		Type t;
	
		/****************************/
		/* [1] Check If Type exists */
		/****************************/
		t = SymbolTable.getInstance().find(type.name);
		if (t == null)
		{
			System.out.format(">> ERROR [%d:%d] non existing type %s\n",2,2,type.name);
			System.exit(0);
		}
		
		/**************************************/
		/* [2] Check That Name does NOT exist */
		/**************************************/
		if (SymbolTable.getInstance().find(name) != null)
		{
			System.out.format(">> ERROR [%d:%d] variable %s already exists in scope\n",2,2,name);				
		}

		/************************************************/
		/* [3] Enter the Identifier to the Symbol Table */
		/************************************************/
		SymbolTable.getInstance().enter(name,t);

		/************************************************************/
		/* [4] Return value is irrelevant for variable declarations */
		/************************************************************/
		return null;		
	}
}
