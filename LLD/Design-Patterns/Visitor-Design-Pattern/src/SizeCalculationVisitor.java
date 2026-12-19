public class SizeCalculationVisitor implements FileSystemVisitor{

    @Override
    public void visit(TextFile file) {
        System.out.println("Calculating size for TextFile : "+file.getName());
    }

    @Override
    public void visit(ImageFile file) {
        System.out.println("Calculating size for ImageFile : "+file.getName());
    }

    @Override
    public void visit(VideoFile file) {
        System.out.println("Calculating size for VideoFile : "+file.getName());
    }

}
