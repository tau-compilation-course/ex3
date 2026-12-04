package ast;

import types.*;
import symboltable.*;

public class AstStmtVarDec extends AstStmt
{
	/*******************************************/
	/* a variable declaration used as a stmt  */
	/*******************************************/
	public AstDecVar varDec;

	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstStmtVarDec(AstDecVar varDec, int lineNumber)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		System.out.print("====================== stmt -> varDec\n");

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.varDec = varDec;
		this.lineNumber = lineNumber;
	}

	/************************************************************/
	/* The printing message for a var dec statement AST node    */
	/************************************************************/
	public void printMe()
	{
		System.out.print("AST NODE VAR DEC STMT\n");

		if (varDec != null) varDec.printMe();

		AstGraphviz.getInstance().logNode(
				serialNumber,
			"STMT\nVAR DEC");

		if (varDec != null) AstGraphviz.getInstance().logEdge(serialNumber,varDec.serialNumber);
	}

	public Type semantMe()
	{
		return varDec.semantMe();
	}
}
