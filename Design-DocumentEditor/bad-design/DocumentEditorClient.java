import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

 class DocumentEditor{
        private List<String>documentElement;
        private String renderDocument;
    public  DocumentEditor(){
        documentElement=new ArrayList<>();
        renderDocument="";
    }
    public void addText(String text){
        documentElement.add(text);
    }
    public void addImage(String path){
        documentElement.add(path);
    }
    public String renderDocument(){
        if(renderDocument.isEmpty()){
            StringBuilder result=new StringBuilder();
            for(String ele:documentElement) {
                if(ele.endsWith(".jpg") || ele.endsWith(".png")){
                     result.append("[Image: ").append(ele).append("]\n");
                }
                else {
                    result.append(ele).append("\n");
                }
            }
            renderDocument=result.toString();
        }
        return renderDocument;
    }
    public void saveToFile() {
        try {
            FileWriter writter=new FileWriter("document.txt");
            writter.write(renderDocument());
            writter.close();
            System.out.println("Saved to file.");

        } catch (IOException e) {
            // TODO: handle exception
            System.out.println("Unable to open file for writing"
            );
        }
    }

}
public class DocumentEditorClient{
    public static void main(String[] args) {
        DocumentEditor document=new DocumentEditor();
        document.addText("Hello World");
        document.addImage("fadslfasdf.jpg");
        document.addText("Bye World");
        System.out.println(document.renderDocument());
        document.saveToFile();
        
    }
}