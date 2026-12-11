public class Main {
    public static void main(String[] args) {

        Playlist playlist=new Playlist();

        playlist.addSong(new Song("Loser","Dino James"));
        playlist.addSong(new Song("MockingBird","Eminem"));
        playlist.addSong(new Song("Yaaron","KK"));

        Iterator<Song> iterator= playlist.createIterator();

        while (iterator.hasNext()){
            Song song=iterator.next();

            System.out.println(song.getName()+" - "+song.getArtist());
        }

    }
}
