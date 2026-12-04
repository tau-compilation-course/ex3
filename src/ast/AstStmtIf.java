package ast;

import types.*;
import symboltable.*;

public class AstStmtIf extends AstStmt
{
	/****************************************************/
	/* if (cond) { body } [else { elseBody }]           */
	/* elseBody is null when there is no else branch    */
	/****************************************************/
	public AstExp cond;
	public AstStmtList body;
	public AstStmtList elseBody;

	/*******************/
	/*  CONSTRUCTOR(S) */
	/*******************/
	public AstStmtIf(AstExp cond, AstStmtList body, AstStmtList elseBody, int lineNumber)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		if (elseBody == null) System.out.print("====================== stmt -> IF ( exp ) { stmtList }\n");
		if (elseBody != null) System.out.print("====================== stmt -> IF ( exp ) { stmtList } ELSE { stmtList }\n");

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.cond = cond;
		this.body = body;
		this.elseBody = elseBody;
		this.lineNumber = lineNumber;
	}

	/****************************************************/
	/* The printing message for an if statement AST node */
	/****************************************************/
	public void printMe()
	{
		System.out.print("AST NODE IF STMT\n");

		if (cond     != null) cond.printMe();
		if (body     != null) body.printMe();
		if (elseBody != null) elseBody.printMe();

		AstGraphviz.getInstance().logNode(
				serialNumber,
			elseBody == null ? "IF (left)\nTHEN right" : "IF\nTHEN\nELSE");

		if (cond     != null) AstGraphviz.getInstance().logEdge(serialNumber,cond.serialNumber);
		if (body     != null) AstGraphviz.getInstance().logEdge(serialNumber,body.serialNumber);
		if (elseBody != null) AstGraphviz.getInstance().logEdge(serialNumber,elseBody.serialNumber);
	}

	public Type semantMe()
	{
		/****************************/
		/* [0] Semant the Condition */
		/****************************/
		if (cond.semantMe() != TypeInt.getInstance())
		{
			System.out.format(">> ERROR [%d:%d] condition inside IF is not integral\n",2,2);
		}
		
		/*************************/
		/* [1] Begin If Scope */
		/*************************/
		SymbolTable.getInstance().beginScope();

		/***************************/
		/* [2] Semant Data Members */
		/***************************/
		body.semantMe();

		/*****************/
		/* [3] End Scope */
		/*****************/
		SymbolTable.getInstance().endScope();

		/***************************************************/
		/* [4] Return value is irrelevant for if statement */
		/**************************************************/
		return null;		
	}	
}
