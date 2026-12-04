package ast;

import types.*;
import symboltable.*;

public class AstExpBinop extends AstExp
{
	/*************************************************/
	/* Operator codes -- use these in the CUP file,  */
	/* e.g. new AstExpBinop(e1, e2, AstExpBinop.PLUS, line) */
	/*************************************************/
	public static final int PLUS   = 0;
	public static final int MINUS  = 1;
	public static final int TIMES  = 2;
	public static final int DIVIDE = 3;
	public static final int LT     = 4;
	public static final int GT     = 5;
	public static final int EQ     = 6;
	public static final int AND    = 7;
	public static final int OR     = 8;

	public int op;
	public AstExp left;
	public AstExp right;

	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstExpBinop(AstExp left, AstExp right, int op, int lineNumber)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		System.out.print("====================== exp -> exp BINOP exp\n");

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.left = left;
		this.right = right;
		this.op = op;
		this.lineNumber = lineNumber;
	}

	/*********************************/
	/* CONVERT op to a printable sop */
	/*********************************/
	public static String opToString(int op)
	{
		switch (op)
		{
			case PLUS:   return "+";
			case MINUS:  return "-";
			case TIMES:  return "*";
			case DIVIDE: return "/";
			case LT:     return "<";
			case GT:     return ">";
			case EQ:     return "=";
			case AND:    return "and";
			case OR:     return "or";
			default:     return "?";
		}
	}

	/*************************************************/
	/* The printing message for a binop exp AST node */
	/*************************************************/
	public void printMe()
	{
		String sop = opToString(op);

		/*************************************/
		/* AST NODE TYPE = AST BINOP EXP */
		/*************************************/
		System.out.print("AST NODE BINOP EXP\n");

		/**************************************/
		/* RECURSIVELY PRINT left + right ... */
		/**************************************/
		if (left != null) left.printMe();
		if (right != null) right.printMe();

		/***************************************/
		/* PRINT Node to AST GRAPHVIZ DOT file */
		/***************************************/
		AstGraphviz.getInstance().logNode(
				serialNumber,
			String.format("BINOP(%s)",sop));

		/****************************************/
		/* PRINT Edges to AST GRAPHVIZ DOT file */
		/****************************************/
		if (left  != null) AstGraphviz.getInstance().logEdge(serialNumber,left.serialNumber);
		if (right != null) AstGraphviz.getInstance().logEdge(serialNumber,right.serialNumber);
	}

	public Type semantMe()
	{
		Type t1 = null;
		Type t2 = null;
		
		if (left  != null) t1 = left.semantMe();
		if (right != null) t2 = right.semantMe();
		
		if ((t1 == TypeInt.getInstance()) && (t2 == TypeInt.getInstance()))
		{
			return TypeInt.getInstance();
		}
		System.exit(0);
		return null;
	}
}
