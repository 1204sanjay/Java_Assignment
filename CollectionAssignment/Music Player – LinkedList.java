import java.util.LinkedList;

class Main {
    public static void main(String args[]) {

        LinkedList<String> songs = new LinkedList<>();

        songs.add("Song 1");
        songs.add("Song 2");
        songs.add("Song 3");
        songs.add("Song 4");
        songs.add("Song 5");

        songs.addFirst("New Song");

        System.out.println("Songs: " + songs);

        songs.removeLast();

        System.out.println("After Removing Last: " + songs);

        System.out.println("First Song: " + songs.getFirst());
        System.out.println("Last Song: " + songs.getLast());
    }
}