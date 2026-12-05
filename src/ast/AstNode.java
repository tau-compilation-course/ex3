package ast;
import types.*;

public abstract class AstNode
{
	/*******************************************/
	/* The serial number is for debug purposes */
	/* In particular, it can help in creating  */
	/* a graphviz dot format of the AST ...    */
	/*******************************************/
	public int serialNumber;

	/*********************************************************/
	/* The line number of the construct this node represents */
	/* (needed for error reporting in semantic analysis)     */
	/*********************************************************/
	public int lineNumber;

	/***********************************************/
	/* The default message for an unknown AST node */
	/***********************************************/
	public void printMe()
	{
		System.out.print("AST NODE UNKNOWN\n");
	}

	public Type semantMe()
	{
		return null;
	}
}
