import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class SpotifyClient 
{
	
	public static void main(String[] args) throws FileNotFoundException 
	{
	
		String inputFile = "testFile5.json"; 
		ArrayList<Song> songs = new ArrayList<>();
		Song newsong = new Song();
		//Song[] songs = new Song[countSongs(inputFile)];
		File inputFilestr = new File(inputFile); 
		Scanner input = new Scanner(inputFilestr);
		String userInput = input.nextLine();
		userInput = input.nextLine();
		String endTimes = "";
		String artistNames = "";
		String trackNames = "";
		int msPlayed = 0;
		
		for(int i = 0; i < countSongs(inputFile); i ++)
		{
			userInput = input.nextLine();
			endTimes = userInput.substring(userInput.indexOf(":")+3, userInput.length()-2);
			
			userInput = input.nextLine();
			artistNames = userInput.substring(userInput.indexOf(":")+3,  userInput.length()-2);
			
			userInput = input.nextLine();
			trackNames = userInput.substring(userInput.indexOf(":")+3,  userInput.length()-2);
			
			userInput = input.nextLine();
			msPlayed = Integer.parseInt(userInput.substring(userInput.indexOf(":")+2));
			
			//songs[i] = new Song(endTimes, artistNames, trackNames, msPlayed);
			newsong = new Song(endTimes, artistNames, trackNames, msPlayed);
			songs.add(newsong);
			
			userInput = input.nextLine();
			userInput = input.nextLine();
		}
		
		collapsePlaylist(songs);
		
		summarizeHistory(songs);

		System.out.println("Here were your favorite 5 artists!");
		System.out.println();
		System.out.println(topFiveArtists(songs));
		ArrayList<String> topfive = topFiveArtists(songs);
		for(int i = 0; i < 5; i++)
		 {
			 System.out.println("Artist " + (i+1));
			 System.out.println("You played " + topfive.get(i) + " " + countArtist(topfive.get(i), songs) + " times.");
			 System.out.println();
		 }
		 
		 
		input.close();
		
		
	}
	
	public static void summarizeHistory(ArrayList<Song> songs)
	{
		int longest1 = 0;
		String longest = "";
		String something = "";
		String artist123 = "";

		for(int i = 0; i < songs.size(); i++)
		{
			System.out.println("Track " + (i+1));
			System.out.println(songs.get(i));
		
		 if(songs.get(i).getMsPlayed() > longest1)
			{
			    artist123 = songs.get(i).getArtist();
				longest1 = songs.get(i).getMsPlayed();
				longest = songs.get(i).getTrackName();
				something = songs.get(i).getMinSec();
			}
		 System.out.println("Here were your favorite 5 artists!");
		 System.out.println();
		 System.out.println(topFiveArtists(songs));
		 ArrayList<String> topfive = topFiveArtists(songs);
		 for(int о = 0; о < 5; о++)
		 {
			 System.out.println("Artist " + (о+1));
			 System.out.println("You played " + topfive.get(о) + " " + countArtist(topfive.get(о), songs) + " times.");
			 System.out.println();
		 }
		}
	 
	 System.out.println("The song you played for the most combined time was: " + "\"" + longest + "\"" + " by " + artist123 + ".\nYou played the song for a total time of: " + something + ".");
	 
	 System.out.println();
	 System.out.println("Looks like your favorite artist was: " + favArtist(songs));
	 System.out.println("You played " + favArtist(songs) + " " + countArtist(favArtist(songs), songs) + " times.");
	}
	
	public static int countArtist(String artistName, ArrayList<Song> songs)
	{
		 int count = 0;
		 for(int i = 0; i < songs.size(); i++)
		 {
			 if(songs.get(i).getArtist().equals(artistName))
			 {
				 count++;
			 }
			 
		 }
		 return count; 
	}

	public static String favArtist(ArrayList<Song> songs)
	{
		  int maxcount = 0;
		  String artist = "";
		  for(int i = 0; i < songs.size(); i++)
		  {
			  if(countArtist(songs.get(i).getArtist(), songs) > maxcount) 
			  {
				  maxcount = countArtist(songs.get(i).getArtist(), songs);
				  artist = songs.get(i).getArtist();
			  }
		  }  
		  return artist;
	}

	public static int countSongs(String filename) throws FileNotFoundException
	{
		File inputFile = new File(filename); 
		Scanner input = new Scanner(inputFile);
		String userInput = "";
		int count = 0;
		while(input.hasNextLine())
		{
			userInput = input.nextLine();
			if(userInput.equals("  {"))
			{
				count++;
			}
		}
		input.close();
		return count;
	}
	
	 public static void removeArtist(ArrayList<Song> songs, String artist)
	 {
		 for(int j = 0; j <= countArtist(artist, songs); j++)
		 {
			 for(int i = 0; i < songs.size(); i++)
			 {
				 if(songs.get(i).getArtist().equals(artist))
				 {
					 songs.remove(i);
				 }
			 }
		 }
	 }

	 public static ArrayList<String> topFiveArtists(ArrayList<Song> songs)
	 {
		 ArrayList<String> artists= new ArrayList<String>();
		 ArrayList<Song> copysongs = new ArrayList<Song>();
		 String artist = "";
		 for(int f = 0; f < songs.size(); f++)
		 {
			 copysongs.add(f, songs.get(f));
		 }
		 for(int i = 0; i < 5; i++)
		 {
			 artist = favArtist(copysongs);
			 artists.add(i, artist);
			 removeArtist(copysongs, artist);
		 }
		 return artists; 
	 }

	 public static void collapsePlaylist(ArrayList<Song> songs)
	 {
		 for(int i = 0; i < songs.size(); i++)
		 {
			 for(int j = songs.size()-1; j > i; j--)
			 {
				 if(songs.get(i).getTrackName().equals(songs.get(j).getTrackName()))
				 {
					 songs.get(i).playSong();
					 songs.get(i).addPlayTime(songs.get(j).getMsPlayed());
					 songs.get(i).addDate(songs.get(j).getDates().get(0));
					 songs.remove(j);
				 }
			 }
		 }
	 }

	
}
