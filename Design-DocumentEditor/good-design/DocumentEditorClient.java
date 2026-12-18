import java.io.FileWriter;
import java.util.*;

interface DocumentElement{
    public abstract String render();
}
class TextElement implements DocumentElement{
    private String text;
    public TextElement(String text){
        this.text=text;
    }
    public String render(){
        return text;
    }
}
class ImageElement implements DocumentElement{
    private String path;
    public ImageElement(String path){
        this.path=path;
    }
    public String render(){
        return "[Image: "+path+"]";
    }
}
class NewlineElement implements DocumentElement{
    public String render(){
        return "\n";
    }
}
class TabSpaceElement implements  DocumentElement{
    public String render(){
        return "\t";
    }
}
//to hold all the elements we create document class
class Document{
    private List<DocumentElement>documentElements=new ArrayList<>();
    public void addElement(DocumentElement e){
        documentElements.add(e);
    }
    public String render(){
        StringBuilder result=new StringBuilder();
        for(DocumentElement e:documentElements){
            result.append(e.render());
        }
        return result.toString();
    }
}
interface Persistance{
    void save(String data);
}
class FileStorage implements  Persistance{
    public void save(String data){
        try {
            FileWriter output=new FileWriter("document.txt");
            output.write(data);
            output.close();
            System.out.println("File saved to document.txt");
            
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error opening the file.");
        }
    }
}
class DBstorage implements Persistance{
    public void save(String data){

    }
}
//Now we create DocumentEditor class to manage client
class DocumentEditor{
    private Document document;
    private Persistance storage;
    private String renderedString="";
    public DocumentEditor(Document document,Persistance storage){
        this.document=document;
        this.storage=storage;
    }
    public void addText(String text){
        document.addElement(new TextElement(text));
    }
    public void addImage(String imagePath){
        document.addElement(new ImageElement(imagePath));
    }
    public void addNewline(){
        document.addElement(new NewlineElement());
    }
    public void addTabspace(){
        document.addElement(new TabSpaceElement());
    }
    public String renderDocument(){
        if(renderedString.isEmpty()){
            renderedString=document.render();
        }
        return renderedString;
    }
    public void saveDocument(){
        storage.save(renderDocument());
    }
}

class DocumentEditorClient{
    public static void main(String[] args) {
        Document document =new Document();
        Persistance storage=new FileStorage();
        DocumentEditor editor=new DocumentEditor(document, storage);
          editor.addText("Hello, world!");
        editor.addNewline();
        editor.addText("This is a real-world document editor example.");
        editor.addNewline();
        editor.addTabspace();
        editor.addText("Indented text after a tab space.");
        editor.addNewline();
        editor.addImage("picture.jpg");
        System.out.println(editor.renderDocument());
        editor.saveDocument();
    }
}