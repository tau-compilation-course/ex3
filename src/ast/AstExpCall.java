package ast;

public class AstExpCall extends AstExp
{
	/*****************************************************/
	/* [object .] funcName ( args )                      */
	/* object is null for a plain call f(...)            */
	/* args is null when there are no arguments          */
	/*****************************************************/
	public AstVar object;
	public String funcName;
	public AstExpList args;

	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstExpCall(AstVar object, String funcName, AstExpList args, int lineNumber)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		if (object == null) System.out.format("====================== callExp -> ID( %s ) ( exps )\n", funcName);
		if (object != null) System.out.format("====================== callExp -> var DOT ID( %s ) ( exps )\n", funcName);

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.object = object;
		this.funcName = funcName;
		this.args = args;
		this.lineNumber = lineNumber;
	}

	/*************************************************/
	/* The printing message for a call exp AST node  */
	/*************************************************/
	public void printMe()
	{
		System.out.format("AST NODE CALL( %s )\n", funcName);

		if (object != null) object.printMe();
		if (args   != null) args.printMe();

		AstGraphviz.getInstance().logNode(
				serialNumber,
			object == null ?
				String.format("CALL\n%s(...)", funcName) :
				String.format("CALL\n...%s(...)", "." + funcName));

		if (object != null) AstGraphviz.getInstance().logEdge(serialNumber,object.serialNumber);
		if (args   != null) AstGraphviz.getInstance().logEdge(serialNumber,args.serialNumber);
	}
}
