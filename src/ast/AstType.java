package ast;

public class AstType extends AstNode
{
	/*****************************************************/
	/* "int", "string", "void", or a class / array name */
	/*****************************************************/
	public String name;

	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstType(String name, int lineNumber)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		System.out.format("====================== type -> %s\n", name);

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.name = name;
		this.lineNumber = lineNumber;
	}

	/*******************************************/
	/* The printing message for a type AST node */
	/*******************************************/
	public void printMe()
	{
		System.out.format("AST NODE TYPE( %s )\n", name);

		AstGraphviz.getInstance().logNode(
				serialNumber,
			String.format("TYPE\n(%s)", name));
	}
}
