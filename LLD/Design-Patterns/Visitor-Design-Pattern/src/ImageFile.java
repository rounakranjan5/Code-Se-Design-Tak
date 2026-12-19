public class ImageFile extends  FileSystemItem{

    public ImageFile(String fileName){
        super(fileName);
    }

    @Override
    public void accept(FileSystemVisitor visitor) {
        visitor.visit(this);
    }
}
