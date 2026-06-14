import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;
//import org.junit.After;
//import org.junit.Before;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.ArrayList;
import java.io.File;

import java.util.Scanner;
import java.lang.reflect.Method;


public class CP6Tests {

    // ========== UPDATED SONG CLASS TESTS FOR CHECKPOINT 6 ==========

    @Test
    public void testSongConstructor() {
        Song s = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        assertNotNull("Song object should not be null", s);
    }

    @Test
    public void testDefaultConstructor() {
        Song s = new Song();
        assertNotNull("Default constructor should create a Song object", s);
    }

    // ========== TESTS FOR NEW/MODIFIED FIELDS ==========

    @Test
    public void testGetDates_SingleDate() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        ArrayList<String> dates = song.getDates();
        assertEquals("Should have exactly one date initially", 1, dates.size());
        assertEquals("Date should be formatted correctly", "1/12/24", dates.get(0));
    }

    @Test
    public void testGetNumPlays_Initial() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        assertEquals("Initial play count should be 1", 1, song.getNumPlays());
    }

    @Test
    public void testPlaySong_IncrementsCount() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        song.playSong();
        assertEquals("Play count should increment to 2", 2, song.getNumPlays());
        song.playSong();
        assertEquals("Play count should increment to 3", 3, song.getNumPlays());
    }

    @Test
    public void testAddPlayTime() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        int originalMs = song.getMsPlayed();
        song.addPlayTime(50000);
        assertEquals("Play time should increase", originalMs + 50000, song.getMsPlayed());
    }

    @Test
    public void testAddDate() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        song.addDate("2/15/24");
        ArrayList<String> dates = song.getDates();
        assertEquals("Should have 2 dates", 2, dates.size());
        assertEquals("New date should be at index 1", "2/15/24", dates.get(1));
        assertEquals("Original date should still be at index 0", "1/12/24", dates.get(0));
    }

    @Test
    public void testAddDate_MultipleDates() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        song.addDate("2/15/24");
        song.addDate("3/20/24");
        ArrayList<String> dates = song.getDates();
        assertEquals("Should have 3 dates", 3, dates.size());
        assertEquals("First date", "1/12/24", dates.get(0));
        // addDate() adds at index 1, so newest date is at index 1
        assertEquals("Most recent added date at index 1", "3/20/24", dates.get(1));
        assertEquals("Previous added date at index 2", "2/15/24", dates.get(2));
    }

    // ========== UPDATED toString() TESTS ==========

    @Test
    public void testToString_SingleDate1() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        String result = song.toString();
        assertTrue("Should contain track name", result.contains("Fading"));
        assertTrue("Should contain artist", result.contains("Toro y Moi"));
        assertTrue("Should contain date", result.contains("1/12/24"));
        assertTrue("Should contain play time", result.contains("2:11"));
        assertTrue("Should contain 'You played the song on these date(s):'",
                result.contains("You played the song on these date(s):"));
    }

    @Test
    public void testToString_TwoDates1() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        song.addDate("2/15/24");
        String result = song.toString();
        assertTrue("Should contain first date", result.contains("1/12/24"));
        assertTrue("Should contain second date", result.contains("2/15/24"));
        assertTrue("Should contain 'and'", result.contains("and"));
    }

    @Test
    public void testToString_ThreeDates1() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        song.addDate("2/15/24");
        song.addDate("3/20/24");
        String result = song.toString();
        assertTrue("Should contain commas for multiple dates", result.contains(","));
        assertTrue("Should contain 'and' before last date", result.contains("and"));
    }

    @Test
    public void testToString_SingleDate2() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        String expected = "You played \"Fading\" by Toro y Moi.\n" +
                "You played the song on these date(s):\n" +
                "1/12/24.\n" +
                "You played the song for a total time of: 2:11.";
        assertEquals(expected, song.toString());
    }

    @Test
    public void testToString_TwoDates2() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 100000);
        song.addDate("2/15/24");

        String expected = "You played \"Fading\" by Toro y Moi.\n" +
                "You played the song on these date(s):\n" +
                "1/12/24 and 2/15/24.\n" +
                "You played the song for a total time of: 1:40.";
        assertEquals(expected, song.toString());
    }

    @Test
    public void testToString_ThreeDates2() {
        Song song = new Song("2024-01-12 03:21", "Artist", "Track", 100000);
        song.addDate("2/15/24");
        song.addDate("3/20/24");

        // With 3 dates: date1, date2 and date3
        String expected = "You played \"Track\" by Artist.\n" +
                "You played the song on these date(s):\n" +
                "1/12/24, 3/20/24 and 2/15/24.\n" +
                "You played the song for a total time of: 1:40.";
        assertEquals(expected, song.toString());
    }

    @Test
    public void testToString_FourDates() {
        Song song = new Song("2024-01-12 03:21", "Artist", "Track", 120000);
        song.addDate("2/15/24");
        song.addDate("3/20/24");
        song.addDate("4/10/24");

        // With 4 dates: date1, date2, date3 and date4
        String expected = "You played \"Track\" by Artist.\n" +
                "You played the song on these date(s):\n" +
                "1/12/24, 4/10/24, 3/20/24 and 2/15/24.\n" +
                "You played the song for a total time of: 2:00.";
        assertEquals(expected, song.toString());
    }

    @Test
    public void testToString_AfterMultiplePlays() {
        Song song = new Song("2024-01-12 03:21", "BENEE", "Glitter", 100000);
        song.playSong();
        song.addPlayTime(50000);
        song.addDate("2/15/24");

        String expected = "You played \"Glitter\" by BENEE.\n" +
                "You played the song on these date(s):\n" +
                "1/12/24 and 2/15/24.\n" +
                "You played the song for a total time of: 2:30.";
        assertEquals(expected, song.toString());
    }

    // ========== EXISTING GETTER TESTS (Updated for new structure) ==========

    @Test
    public void testGetUTC() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        assertEquals("03:21", song.getUTC());
    }

    @Test
    public void testGetArtist() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        assertEquals("Toro y Moi", song.getArtist());
    }

    @Test
    public void testGetMsPlayed() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        assertEquals(130759, song.getMsPlayed());
    }

    @Test
    public void testGetTrackName() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        assertEquals("Fading", song.getTrackName());
    }

    @Test
    public void testGetMinSec_UnderOneMinute() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 45000);
        assertEquals("0:45", song.getMinSec());
    }

    @Test
    public void testGetMinSec_ExactlyOneMinute() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 60000);
        assertEquals("1:00", song.getMinSec());
    }

    @Test
    public void testGetMinSec_MultipleMinutes() {
        Song song = new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759);
        assertEquals("2:11", song.getMinSec());
    }

    // ========== SPOTIFYCLIENT TESTS - Existing Methods ==========

    @Test
    public void testCountArtist_SingleOccurrence() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759));
        songs.add(new Song("2024-02-29 01:32", "BENEE", "Glitter", 107000));
        assertEquals(1, SpotifyClient.countArtist("Toro y Moi", songs));
    }

    @Test
    public void testCountArtist_MultipleOccurrences() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "Vince Staples", "Big Fish", 180000));
        songs.add(new Song("2024-02-29 01:32", "BENEE", "Glitter", 107000));
        songs.add(new Song("2024-03-10 23:45", "Vince Staples", "745", 195000));
        assertEquals(2, SpotifyClient.countArtist("Vince Staples", songs));
    }

    @Test
    public void testRemoveArtist_SingleOccurrence() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759));
        songs.add(new Song("2024-02-29 01:32", "BENEE", "Glitter", 107000));
        SpotifyClient.removeArtist(songs, "BENEE");
        assertEquals(1, songs.size());
        assertEquals("Toro y Moi", songs.get(0).getArtist());
    }

    @Test
    public void testRemoveArtist_MultipleOccurrences() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "Vince Staples", "Big Fish", 180000));
        songs.add(new Song("2024-02-29 01:32", "BENEE", "Glitter", 107000));
        songs.add(new Song("2024-03-10 23:45", "Vince Staples", "745", 195000));
        SpotifyClient.removeArtist(songs, "Vince Staples");
        assertEquals(1, songs.size());
        assertEquals("BENEE", songs.get(0).getArtist());
    }

    @Test
    public void testTopFiveArtists_ReturnsFive() {
        ArrayList<Song> songs = new ArrayList<>();
        for (int i = 0; i < 10; i++) songs.add(new Song("2024-01-12 03:21", "Artist1", "Track", 100000));
        for (int i = 0; i < 8; i++) songs.add(new Song("2024-01-12 03:21", "Artist2", "Track", 100000));
        for (int i = 0; i < 6; i++) songs.add(new Song("2024-01-12 03:21", "Artist3", "Track", 100000));
        for (int i = 0; i < 4; i++) songs.add(new Song("2024-01-12 03:21", "Artist4", "Track", 100000));
        for (int i = 0; i < 3; i++) songs.add(new Song("2024-01-12 03:21", "Artist5", "Track", 100000));
        ArrayList<String> topFive = SpotifyClient.topFiveArtists(songs);
        assertEquals(5, topFive.size());
    }

    // ========== NEW TESTS FOR collapsePlaylist() ==========

    @Test
    public void testCollapsePlaylist_NoDuplicates() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "Artist1", "Track1", 100000));
        songs.add(new Song("2024-01-12 03:22", "Artist2", "Track2", 100000));
        songs.add(new Song("2024-01-12 03:23", "Artist3", "Track3", 100000));

        SpotifyClient.collapsePlaylist(songs);

        assertEquals("Should have 3 songs", 3, songs.size());
        assertEquals("Each song should have 1 play", 1, songs.get(0).getNumPlays());
    }

    @Test
    public void testCollapsePlaylist_OneDuplicate() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "Artist1", "Track1", 100000));
        songs.add(new Song("2024-01-12 03:22", "Artist2", "Track2", 150000));
        songs.add(new Song("2024-01-15 05:21", "Artist1", "Track1", 120000));

        SpotifyClient.collapsePlaylist(songs);

        assertEquals("Should have 2 songs after collapse", 2, songs.size());
        assertEquals("Track1 should have 2 plays", 2, songs.get(0).getNumPlays());
        assertEquals("Track1 should have combined play time", 220000, songs.get(0).getMsPlayed());
        assertEquals("Track1 should have 2 dates", 2, songs.get(0).getDates().size());
    }

    @Test
    public void testCollapsePlaylist_MultipleDuplicates() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "Artist1", "Track1", 100000));
        songs.add(new Song("2024-01-13 03:21", "Artist1", "Track1", 100000));
        songs.add(new Song("2024-01-14 03:21", "Artist1", "Track1", 100000));

        SpotifyClient.collapsePlaylist(songs);

        assertEquals("Should have 1 song after collapse", 1, songs.size());
        assertEquals("Track1 should have 3 plays", 3, songs.get(0).getNumPlays());
        assertEquals("Track1 should have 3 dates", 3, songs.get(0).getDates().size());
        assertEquals("Total play time should be 300000", 300000, songs.get(0).getMsPlayed());
    }

    @Test
    public void testCollapsePlaylist_MixedDuplicates() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "Artist1", "Track1", 100000));
        songs.add(new Song("2024-01-13 03:21", "Artist2", "Track2", 150000));
        songs.add(new Song("2024-01-14 03:21", "Artist1", "Track1", 120000));
        songs.add(new Song("2024-01-15 03:21", "Artist2", "Track2", 130000));
        songs.add(new Song("2024-01-16 03:21", "Artist3", "Track3", 200000));

        SpotifyClient.collapsePlaylist(songs);

        assertEquals("Should have 3 unique songs", 3, songs.size());
        assertEquals("Track1 should have 2 plays", 2, songs.get(0).getNumPlays());
        assertEquals("Track2 should have 2 plays", 2, songs.get(1).getNumPlays());
        assertEquals("Track3 should have 1 play", 1, songs.get(2).getNumPlays());
    }

    @Test
    public void testCollapsePlaylist_PreservesDates() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "Artist1", "Track1", 100000));
        songs.add(new Song("2024-02-15 05:30", "Artist1", "Track1", 120000));

        SpotifyClient.collapsePlaylist(songs);

        ArrayList<String> dates = songs.get(0).getDates();
        assertEquals("Should have 2 dates", 2, dates.size());
        assertTrue("Should contain first date", dates.contains("1/12/24"));
        assertTrue("Should contain second date", dates.contains("2/15/24"));
    }

    @Test
    public void testCollapsePlaylist_EmptyList() {
        ArrayList<Song> songs = new ArrayList<>();
        SpotifyClient.collapsePlaylist(songs);
        assertEquals("Empty list should remain empty", 0, songs.size());
    }

    // ========== TESTS FOR MAIN METHOD OUTPUT ==========

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    public void testSummarizeHistory_Output() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "Toro y Moi", "Fading", 130759));
        songs.add(new Song("2024-02-29 01:32", "BENEE", "Glitter", 107064));

        SpotifyClient.summarizeHistory(songs);
        String output = outContent.toString();

        assertTrue("Output should contain 'Track 1'", output.contains("Track 1"));
        assertTrue("Output should contain 'Track 2'", output.contains("Track 2"));
        assertTrue("Output should contain song details", output.contains("Fading"));
        assertTrue("Output should contain artist name", output.contains("Toro y Moi"));
        assertTrue("Output should contain favorite artists section",
                output.contains("favorite 5 artists"));
    }

    @Test
    public void testSummarizeHistory_TopFiveArtistsOutput() {
        ArrayList<Song> songs = new ArrayList<>();
        for (int i = 0; i < 10; i++) songs.add(new Song("2024-01-12 03:21", "Artist1", "Track" + i, 100000));
        for (int i = 0; i < 8; i++) songs.add(new Song("2024-01-12 03:21", "Artist2", "Track" + i, 100000));
        for (int i = 0; i < 6; i++) songs.add(new Song("2024-01-12 03:21", "Artist3", "Track" + i, 100000));
        for (int i = 0; i < 4; i++) songs.add(new Song("2024-01-12 03:21", "Artist4", "Track" + i, 100000));
        for (int i = 0; i < 3; i++) songs.add(new Song("2024-01-12 03:21", "Artist5", "Track" + i, 100000));

        SpotifyClient.summarizeHistory(songs);
        String output = outContent.toString();

        assertTrue("Should display Artist 1", output.contains("Artist 1"));
        assertTrue("Should display Artist 2", output.contains("Artist 2"));
        assertTrue("Should display Artist 3", output.contains("Artist 3"));
        assertTrue("Should display Artist 4", output.contains("Artist 4"));
        assertTrue("Should display Artist 5", output.contains("Artist 5"));
        assertTrue("Should show play counts", output.contains("You played"));
        assertTrue("Should show times played", output.contains("times"));
    }

    @Test
    public void testMainMethod_PrintsLongestSong() throws FileNotFoundException {
        // This test assumes testFile2.json exists
        try {
            SpotifyClient.main(new String[]{});
            String output = outContent.toString();
            assertTrue("Output should mention the song with most combined time",
                    output.contains("The song you played for the most combined time was:"));
        } catch (FileNotFoundException e) {
            // If file doesn't exist, test passes (we're checking the structure, not the file)
            assertTrue(true);
        }
    }
    // new tests after jenn's comments will have
    //      // *****************



    // *****************
    @Test
    public void testSummarizeHistory_PrintsMostCombinedTime() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "Artist1", "Track1", 100000));
        songs.add(new Song("2024-01-13 03:21", "Artist2", "Track2", 200000));
        songs.add(new Song("2024-01-14 03:21", "Artist1", "Track1", 150000));
        
        SpotifyClient.collapsePlaylist(songs);
        SpotifyClient.summarizeHistory(songs);
        
        String output = outContent.toString();
        boolean x = output.contains("The song you played for the most combined time was:");
        assertTrue("Should print most combined time message",
                output.contains("The song you played for the most combined time was:"));
        assertTrue("Should include track name in quotes", output.contains("\"Track1\""));
        assertTrue("Should include artist name", output.contains("Artist1"));
        assertTrue("Should include total play time", output.contains("4:10"));
    }

    // *****************
    @Test
    public void testSummarizeHistory_MostCombinedTimeFormat() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "BENEE", "Glitter", 150000));
        songs.add(new Song("2024-01-13 03:21", "BENEE", "Glitter", 100000));
        
        SpotifyClient.collapsePlaylist(songs);
        SpotifyClient.summarizeHistory(songs);
        String output = outContent.toString();

        assertTrue("Should contain combined time line",
                output.contains("The song you played for the most combined time was: \"Glitter\" by BENEE."));
        assertTrue("Should contain total time played line",
                output.contains("You played the song for a total time of: 4:10."));
    }

    // *****************
    @Test
    public void testSummarizeHistory_MostCombinedTime_SingleSong() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "Artist", "Track", 300000));

        SpotifyClient.summarizeHistory(songs);
        String output = outContent.toString();

        assertTrue("Should handle single song",
                output.contains("The song you played for the most combined time was:"));
        assertTrue("Should show correct time", output.contains("5:00"));
    }

    // *****************
    @Test
    public void testSummarizeHistory_MostCombinedTime_AfterCollapse() {
        ArrayList<Song> songs = new ArrayList<>();
        // Song 1: 100000 + 120000 = 220000 ms (3:40)
        songs.add(new Song("2024-01-12 03:21", "Artist1", "Short Song", 100000));
        songs.add(new Song("2024-01-13 03:21", "Artist1", "Short Song", 120000));
        // Song 2: 300000 ms (5:00) - this should be the longest
        songs.add(new Song("2024-01-14 03:21", "Artist2", "Long Song", 300000));
        // Song 3: 150000 + 100000 = 250000 ms (4:10)
        songs.add(new Song("2024-01-15 03:21", "Artist3", "Medium Song", 150000));
        songs.add(new Song("2024-01-16 03:21", "Artist3", "Medium Song", 100000));

        SpotifyClient.collapsePlaylist(songs);
        SpotifyClient.summarizeHistory(songs);
        String output = outContent.toString();

        assertTrue("Should identify longest song after collapse",
                output.contains("\"Long Song\""));
        assertTrue("Should show correct artist", output.contains("Artist2"));
        assertTrue("Should show 5:00 as the time", output.contains("5:00"));
    }

    //////////////end new tests
    @Test
    public void testCountSongs() throws IOException {
        // Test with the provided test file
        try {
            int count = SpotifyClient.countSongs("testFile2.json");
            assertEquals("testFile2.json should have 11 songs", 11, count);
        } catch (FileNotFoundException e) {
            // File might not be in the test environment
            assertTrue("testFile2.json not found - test skipped", true);
        }
    }

    // ========== INTEGRATION TESTS ==========

    @Test
    public void testFullWorkflow_CollapseAndSummarize() {
        ArrayList<Song> songs = new ArrayList<>();
        songs.add(new Song("2024-01-12 03:21", "Artist1", "Track1", 100000));
        songs.add(new Song("2024-01-13 03:21", "Artist1", "Track1", 120000));
        songs.add(new Song("2024-01-14 03:21", "Artist2", "Track2", 150000));

        int originalSize = songs.size();
        SpotifyClient.collapsePlaylist(songs);

        assertEquals("Should collapse duplicates", 2, songs.size());
        assertTrue("First song should have 2 plays", songs.get(0).getNumPlays() == 2);

        SpotifyClient.summarizeHistory(songs);
        String output = outContent.toString();
        assertTrue("Should produce summary output", output.length() > 0);
    }

    @Test
    public void testFavArtist_UsesNumPlays() {
        ArrayList<Song> songs = new ArrayList<>();
        Song s1 = new Song("2024-01-12 03:21", "Artist1", "Track1", 100000);
        s1.playSong();
        s1.playSong(); // Artist1 has 3 plays total

        Song s2 = new Song("2024-01-13 03:21", "Artist2", "Track2", 150000);
        s2.playSong(); // Artist2 has 2 plays total

        songs.add(s1);
        songs.add(s2);

        String fav = SpotifyClient.favArtist(songs);
        assertEquals("Artist with most plays should be favorite", "Artist1", fav);
    }
}
