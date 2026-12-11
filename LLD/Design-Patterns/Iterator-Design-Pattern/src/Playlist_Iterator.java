import java.util.List;

public class Playlist_Iterator implements Iterator<Song>{

    private List<Song> songs;
    private int position;

    public Playlist_Iterator(List<Song> songs){
        this.songs=songs;
        this.position=0;
    }

    @Override
    public boolean hasNext() {
        return position < songs.size();
    }

    @Override
    public Song next() {
        if (!hasNext()) return null;

        Song song=songs.get(position);
        position++;

        return song;
    }
}
