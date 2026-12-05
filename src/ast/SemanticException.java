package ast;

public class SemanticException extends RuntimeException
{
	public int lineNumber;

	public SemanticException(int lineNumber)
	{
		this.lineNumber = lineNumber;
	}
}