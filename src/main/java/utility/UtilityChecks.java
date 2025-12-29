package utility;

import exception.HandleException;
public class UtilityChecks{
 
public static void nullCheck(Object input) throws HandleException
{
	nullCheck(input,"","");
}

public static void nullCheck(Object input,Object input2) throws HandleException
{
	nullCheck(input,input2,"");
}

public static void nullCheck(Object input,Object input2,Object input3) throws HandleException
{
	if(input==null||input2==null||input3==null)
	{
		throw new HandleException("Null value entered, please enter valid values");
	}
}

public static void indexCheck(int index,int len) throws HandleException
{
	if (index < 0 || index > len-1) {
	    throw new HandleException("Invalid index");
	}
}
}
