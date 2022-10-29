/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mail;

/**
 *
 * @author ElitBook
 */

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Reporting {

    public static void main(String[] arg) {
        try {
            SimpleDateFormat sf=new SimpleDateFormat("yyyy-MM-dd");
            Date d=new Date();
            
            String da=sf.format(d);
            
            Document document=new Document();
            ByteArrayOutputStream barr=new ByteArrayOutputStream();
            PdfWriter.getInstance(document, barr);
            
            if(!document.isOpen()){
                document.open();
            }
            
            //HEAD//
            Image image=Image.getInstance("");
            image.scaleAbsolute(200, 40);
            image.setAlignment(Element.ALIGN_LEFT);
            Paragraph title=new Paragraph();
            title.add(image);
            //END HEAD//
            
            //BEGIN TEXT
            Paragraph datepara=new Paragraph(new Chunk("MCH on, "+da,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL)));
            datepara.setAlignment(Element.ALIGN_RIGHT);
            
            LineSeparator UNDERLINE =new LineSeparator(0,100,null,Element.ALIGN_LEFT,-5);
            Paragraph title1=new Paragraph(new Chunk("RAPPORT OF ALL ITEMS RETURNED",FontFactory.getFont(FontFactory.TIMES_ROMAN,15,Font.BOLD)));
            title1.setAlignment(Element.ALIGN_CENTER);
            
            Font infoTitleFont=FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL);
            Font infoDateFont=FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL);
//            Font infoTitleFont=FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL);
            
            
            try {
                document.add(title1);
                document.add(datepara);
                document.add(UNDERLINE);
                
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }
    }
}
