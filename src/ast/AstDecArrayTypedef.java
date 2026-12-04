package ast;

public class AstDecArrayTypedef extends AstDec
{
	/***********************************/
	/* array name = elementType[] ;    */
	/***********************************/
	public String name;
	public AstType elementType;

	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstDecArrayTypedef(String name, AstType elementType, int lineNumber)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		System.out.format("====================== arrayTypedef -> ARRAY ID( %s ) EQ type [ ] SEMICOLON\n", name);

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.name = name;
		this.elementType = elementType;
		this.lineNumber = lineNumber;
	}

	/*********************************************************/
	/* The printing message for an array typedef AST node    */
	/*********************************************************/
	public void printMe()
	{
		System.out.format("AST NODE ARRAY TYPEDEF( %s )\n", name);

		if (elementType != null) elementType.printMe();

		AstGraphviz.getInstance().logNode(
				serialNumber,
			String.format("ARRAY\nTYPEDEF\n(%s)", name));

		if (elementType != null) AstGraphviz.getInstance().logEdge(serialNumber,elementType.serialNumber);
	}
}
