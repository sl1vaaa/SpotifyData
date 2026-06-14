import java.util.ArrayList;

public class Song 
{
		// Fields
	
		private String endTime;
		private ArrayList<String> dates;
		private String ArtistName;
		private String TrackName;
		private int time;
	    private int numPlays;
	    
	    // Constructor
	    public Song(String endDateAndTime, String artist, String trackName, int msPlayed)
	    {
	    	this.ArtistName = artist;
	    	this.TrackName = trackName;
	    	this.time = msPlayed;
	    	this.dates = new ArrayList<String>();
	    	setDate(endDateAndTime);
	    	setUTC(endDateAndTime);
	    	this.numPlays += 1;
	    }
	
	    // Default Constructor
	    
	    public Song()
	    {
	    	this.endTime = "05:41";
	    	this.dates = new ArrayList<>();
	    	this.ArtistName = "Imagine Dragons";
	    	this.TrackName = "Demons";
	    	this.time =  1920;


	    	
	    }
	    public void addDate(String date)
	    {
	    	this.dates.add(1, date);
	    }
	    public void playSong()
	    {
	    	this.numPlays += 1;
	    }
	    public void addPlayTime(int additionalTime)
	    {
	    	this.time += additionalTime;
	    }
	    
	    public String getArtist()
	    {
	    	return this.ArtistName;
	    }

	    public String getTrackName()
	    {
	    	return this.TrackName;
	    }

	    public int getMsPlayed()
	    {
	    	return this.time;
	    }

	    public ArrayList<String> getDates()
	    {
	    	return this.dates;
	    }
	    
	    public String getUTC()
	    {
	    	return this.endTime;
	    }
	    public int getNumPlays()
	    {
	    	return this.numPlays;
	    }
	    
	    private void setDate(String endDateAndTime)
	    {
	    	String month = endDateAndTime.substring(5, 7);
	    	String day = endDateAndTime.substring(8, 10);
	    	String year = endDateAndTime.substring(2, 4);
	    	
	    	if(Integer.parseInt(month) < 10)
	    	{
	    		month = endDateAndTime.substring(6, 7);
	    	}
	    	if(Integer.parseInt(day) < 10)
	    	{
	    		day = endDateAndTime.substring(9, 10);
	    	}
	    	
	    	this.dates.add(0, month + "/" + day + "/" + year);
	    }
	    
	    
	    public void setUTC(String endDateAndTime)
	    {
	    	this.endTime =  endDateAndTime.substring(11);
	    }

	    
	    
	    public String getMinSec()
		{
			int normalseconds =(int) Math.round(this.time/1000.0);
			int minutes = normalseconds/60;
			int seconds = normalseconds%60;
			if(seconds < 10)
			{
				return minutes + ":0" + seconds;
			}
			else
			{
				return minutes + ":" + seconds;
			}
		}
	    
	    
	    public String toString()
	    {
	    	String output = "You played \"" +  TrackName  + "\" by " + ArtistName + ".\nYou played the song on these date(s):\n";
	    	if(dates.size()>1)
	    	{
	    		if(dates.size() > 2)
	    		{
	    			for(int i = 0; i < dates.size()-1; i++)
	    			{
	    				if(i == dates.size()-2)
	    				{
	    					output += dates.get(i) + " ";
	    				}
	    				else
	    				{
	    					output += dates.get(i)+ ", ";
	    				}
	    			}
	    			output += "and " + dates.get(dates.size()-1)+".";
	    		}
	    		else
	    		{
	    			for(int i = 0; i < dates.size()-1; i++)
	    			{
	    				output += dates.get(i);
	    			}
	    			output += " and " + dates.get(dates.size()-1) + ".";
	    		}
	    	}
	    	else
	    	{
	    		output += dates.get(dates.size()-1) + ".";
	    	}
	    	
	    	return output + "\nYou played the song for a total time of: " + getMinSec() + ".";
	    }
	    
	    
}