public class VirusCalculationVisitor implements FileSystemVisitor{

    @Override
    public void visit(TextFile file) {
        System.out.println("Scanning TextFile : "+file.getName());
    }

    @Override
    public void visit(ImageFile file) {
        System.out.println("Scanning ImageFile : "+file.getName());
    }

    @Override
    public void visit(VideoFile file) {
        System.out.println("Scanning VideoFile : "+file.getName());
    }

}
