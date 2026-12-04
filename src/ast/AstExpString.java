package ast;

import types.*;
import symboltable.*;

public class AstExpString extends AstExp
{
	public String value;

	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstExpString(String value, int lineNumber)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		System.out.format("====================== exp -> STRING( %s )\n", value);

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.value = value;
		this.lineNumber = lineNumber;
	}

	/***************************************************/
	/* The printing message for a string exp AST node  */
	/***************************************************/
	public void printMe()
	{
		System.out.format("AST NODE STRING( %s )\n", value);

		/********************************************************/
		/* Escape quotes so the graphviz label stays well formed */
		/********************************************************/
		AstGraphviz.getInstance().logNode(
				serialNumber,
			String.format("STRING(%s)", value.replace("\"", "\\\"")));
	}

	public Type semantMe()
	{
		return TypeString.getInstance();
	}
}
