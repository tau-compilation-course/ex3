package ast;

import types.*;
import symboltable.*;

public class AstExpNil extends AstExp
{
	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstExpNil(int lineNumber)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		System.out.print("====================== exp -> NIL\n");

		this.lineNumber = lineNumber;
	}

	/************************************************/
	/* The printing message for a nil exp AST node  */
	/************************************************/
	public void printMe()
	{
		System.out.print("AST NODE NIL\n");

		AstGraphviz.getInstance().logNode(
				serialNumber,
			"NIL");
	}

	public Type semantMe()
	{
		return TypeNil.getInstance();
	}
}
