public class CompressionCalculationVisitor implements FileSystemVisitor{

    @Override
    public void visit(TextFile file) {
        System.out.println("Compressing TextFile : "+file.getName());
    }

    @Override
    public void visit(ImageFile file) {
        System.out.println("Compressing ImageFile : "+file.getName());
    }

    @Override
    public void visit(VideoFile file) {
        System.out.println("Compressing VideoFile : "+file.getName());
    }

}
