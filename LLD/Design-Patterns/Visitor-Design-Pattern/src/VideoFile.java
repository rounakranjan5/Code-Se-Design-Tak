public class VideoFile extends FileSystemItem{

    public VideoFile(String fileName){
        super(fileName);
    }

    @Override
    public void accept(FileSystemVisitor visitor) {
        visitor.visit(this);
    }

}
