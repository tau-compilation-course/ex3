package ast;

import types.*;
import symboltable.*;

public class AstParamList extends AstNode
{
	/****************/
	/* DATA MEMBERS */
	/****************/
	public AstParam head;
	public AstParamList tail;

	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstParamList(AstParam head, AstParamList tail)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		if (tail != null) System.out.print("====================== params -> param COMMA params\n");
		if (tail == null) System.out.print("====================== params -> param             \n");

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.head = head;
		this.tail = tail;
		if (head != null) this.lineNumber = head.lineNumber;
	}

	/******************************************************/
	/* The printing message for a param list AST node     */
	/******************************************************/
	public void printMe()
	{
		System.out.print("AST NODE PARAM LIST\n");

		if (head != null) head.printMe();
		if (tail != null) tail.printMe();

		AstGraphviz.getInstance().logNode(
				serialNumber,
			"PARAM\nLIST\n");

		if (head != null) AstGraphviz.getInstance().logEdge(serialNumber,head.serialNumber);
		if (tail != null) AstGraphviz.getInstance().logEdge(serialNumber,tail.serialNumber);
	}

	public TypeList semantMe()
	{
		if (tail == null)
		{
			return new TypeList(
				head.semantMe(),
				null);
		}
		else
		{
			return new TypeList(
				head.semantMe(),
				tail.semantMe());
		}
	}
}
