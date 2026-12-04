package ast;

public class AstExpNew extends AstExp
{
	/**********************************************/
	/* new type          (size == null)           */
	/* new type [ size ] (array allocation)       */
	/**********************************************/
	public AstType type;
	public AstExp size;

	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstExpNew(AstType type, AstExp size, int lineNumber)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		if (size == null) System.out.print("====================== newExp -> NEW type\n");
		if (size != null) System.out.print("====================== newExp -> NEW type [ exp ]\n");

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.type = type;
		this.size = size;
		this.lineNumber = lineNumber;
	}

	/************************************************/
	/* The printing message for a new exp AST node  */
	/************************************************/
	public void printMe()
	{
		System.out.print("AST NODE NEW EXP\n");

		if (type != null) type.printMe();
		if (size != null) size.printMe();

		AstGraphviz.getInstance().logNode(
				serialNumber,
			size == null ? "NEW" : "NEW\n...[...]");

		if (type != null) AstGraphviz.getInstance().logEdge(serialNumber,type.serialNumber);
		if (size != null) AstGraphviz.getInstance().logEdge(serialNumber,size.serialNumber);
	}
}
