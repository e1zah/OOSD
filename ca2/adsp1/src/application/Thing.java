package application;

public class Thing {
	
	protected String name;
	protected int value;
	
	public Thing(String name, int value)
	{
		this.name = name;
		this.value = value;
	}
	
	public String getName()
	{return name;
	}
	
	public int getValue()
	{
		return value;
	}
	
	public int countVowels()
	{
		int count= 0;

		String lowerName = name.toLowerCase();
		for(int i = 0; i< lowerName.length(); i++)
		{
			char c = lowerName.charAt(i);
		
		if(c=='a' || c=='e' ||c=='o' || c=='u' || c=='i')
		{
			System.out.println("vowel found");
		}else
		{
			System.out.println("vowel not found");
		}
		}
		return count;
	}
		
		public String toString()
		{
			return "the name" + this.name + "has vowels" + this.value;
			
		}
	
	}


