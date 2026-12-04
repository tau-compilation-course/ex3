package ast;

import types.*;
import symboltable.*;

public class AstDecClass extends AstDec
{
	/******************************************************/
	/* class name [extends parentName] { fields }         */
	/* parentName is null when there is no EXTENDS        */
	/* fields contains AstDecVar / AstDecFunc nodes       */
	/******************************************************/
	public String name;
	public String parentName;
	public AstDecList fields;

	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstDecClass(String name, String parentName, AstDecList fields, int lineNumber)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		if (parentName == null) System.out.format("====================== classDec -> CLASS ID( %s ) { cFields }\n", name);
		if (parentName != null) System.out.format("====================== classDec -> CLASS ID( %s ) EXTENDS ID( %s ) { cFields }\n", name, parentName);

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.name = name;
		this.parentName = parentName;
		this.fields = fields;
		this.lineNumber = lineNumber;
	}

	/****************************************************/
	/* The printing message for a class dec AST node    */
	/****************************************************/
	public void printMe()
	{
		System.out.format("AST NODE CLASS DEC( %s )\n", name);

		if (fields != null) fields.printMe();

		AstGraphviz.getInstance().logNode(
				serialNumber,
			parentName == null ?
				String.format("CLASS\nDEC\n(%s)", name) :
				String.format("CLASS\nDEC\n(%s extends %s)", name, parentName));

		if (fields != null) AstGraphviz.getInstance().logEdge(serialNumber,fields.serialNumber);
	}

	public Type semantMe()
	{	
		/*************************/
		/* [1] Begin Class Scope */
		/*************************/
		SymbolTable.getInstance().beginScope();

		/***************************/
		/* [2] Semant Data Members */
		/***************************/
		// TODO: collect the data members into a TypeList (fields is an AstDecList here)
		if (fields != null) fields.semantMe();
		TypeClass t = new TypeClass(null,name,null);

		/*****************/
		/* [3] End Scope */
		/*****************/
		SymbolTable.getInstance().endScope();

		/************************************************/
		/* [4] Enter the Class Type to the Symbol Table */
		/************************************************/
		SymbolTable.getInstance().enter(name,t);

		/*********************************************************/
		/* [5] Return value is irrelevant for class declarations */
		/*********************************************************/
		return null;		
	}
}
