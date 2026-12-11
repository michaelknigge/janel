package testpackage;

import java.lang.management.ManagementFactory;
import java.util.Iterator;

public class TestLaunch052
{
	public static void main(String[] args)
	{
		String lastHeapOption = null;
		for (Iterator options = ManagementFactory.getRuntimeMXBean().getInputArguments().iterator(); options.hasNext();)
		{
			String option = (String) options.next();
			if (option.startsWith("-Xmx"))
			{
				lastHeapOption = option;
			}
		}
		if (!("-Xmx" + args[0]).equals(lastHeapOption))
		{
			throw new AssertionError("Expected -Xmx" + args[0] + " as last heap option, got " + lastHeapOption);
		}
		if (!"after".equals(System.getProperty("include.order")))
		{
			throw new AssertionError("A LAP option after the include must override the included option");
		}
		System.out.println("TestLaunch052 SUCCESSFUL");
	}
}
