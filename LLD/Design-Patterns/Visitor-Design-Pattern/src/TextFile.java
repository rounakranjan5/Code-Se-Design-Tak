public class TextFile extends FileSystemItem{

    private String content;

    public TextFile(String fileName,String fileContent){
        super(fileName);
        this.content=fileContent;
    }

    public String getContent() {
        return content;
    }

    @Override
    public void accept(FileSystemVisitor visitor) {
        visitor.visit(this);
    }
}
