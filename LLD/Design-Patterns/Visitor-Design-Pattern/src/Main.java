public class Main {

    // standard defn:
        /*
            Allows to add new operation to existing classes without changing there structure. Seperates operation from the object it operates.
         */

    // Visitor v/s Strategy design pattern
        /*
         - strategy -> when no. of operations remains same but way to do that operation differs and have multiple ways to do that specific operation

         - visitor -> when way to do a specific operation is only 1 and the no. of operations differs and if we dont want to break SRP and OCP of SOLID so we use visitor in that case

         */


    public static void main(String[] args) {


        FileSystemItem img=new ImageFile("sample.jpg");

        img.accept(new CompressionCalculationVisitor());
        img.accept(new SizeCalculationVisitor());
        img.accept(new VirusCalculationVisitor());

        FileSystemItem vid=new VideoFile("test.mp4");
        vid.accept(new CompressionCalculationVisitor());

        FileSystemItem txt=new TextFile("sample.txt","This is the sample.txt file content");
        txt.accept(new SizeCalculationVisitor());

    }

}
