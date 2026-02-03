/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Servlet;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class CreateZipFileFromMultipleFilesWithZipOutputStream {

    public void createZip(String filename, String path) {

        String zipFile = path + filename + ".zip";
        String[] srcFiles = {"D:/VAT-TINXSYS/DLMB.txt", "D:/VAT-TINXSYS/BDWS.txt", "D:/VAT-TINXSYS/PBIN.txt", "D:/VAT-TINXSYS/CMSD.txt", "D:/VAT-TINXSYS/OMDL.txt", "D:/VAT-TINXSYS/CIDL.txt", "D:/VAT-TINXSYS/CUDL.txt", "D:/VAT-TINXSYS/CBDL.txt", "D:/VAT-TINXSYS/CIDLOnline.txt", "D:/VAT-TINXSYS/CUDLONLINE.txt", "D:/VAT-TINXSYS/WDWS.txt"};
        try {
            System.out.println("create Zip file " + zipFile);

            // create byte buffer
            byte[] buffer = new byte[1024];

            FileOutputStream fos = new FileOutputStream(zipFile);

            ZipOutputStream zos = new ZipOutputStream(fos);

            for (int i = 0; i < srcFiles.length; i++) {

                File srcFile = new File(srcFiles[i]);

                FileInputStream fis = new FileInputStream(srcFile);

                // begin writing a new ZIP entry, positions the stream to the start of the entry data
                zos.putNextEntry(new ZipEntry(srcFile.getName()));

                int length;

                while ((length = fis.read(buffer)) > 0) {
                    zos.write(buffer, 0, length);
                }

                zos.closeEntry();

                // close the InputStream
                fis.close();

            }

            // close the ZipOutputStream
            zos.close();

        } catch (IOException ioe) {
            System.out.println("Error creating zip file: " + ioe);
        }

    }

}

//    public static void main(String[] args) {
//         
//        String zipFile = "D:/VAT-TINXSYS/archive.zip";
//         
//        String[] srcFiles = {"D:/VAT-TINXSYS/DLMB2022-01-31.txt"};
//         
//        try {
//             
//            // create byte buffer
//            byte[] buffer = new byte[1024];
// 
//            FileOutputStream fos = new FileOutputStream(zipFile);
// 
//            ZipOutputStream zos = new ZipOutputStream(fos);
//             
//            for (int i=0; i < srcFiles.length; i++) {
//                 
//                File srcFile = new File(srcFiles[i]);
// 
//                FileInputStream fis = new FileInputStream(srcFile);
// 
//                // begin writing a new ZIP entry, positions the stream to the start of the entry data
//                zos.putNextEntry(new ZipEntry(srcFile.getName()));
//                 
//                int length;
// 
//                while ((length = fis.read(buffer)) > 0) {
//                    zos.write(buffer, 0, length);
//                }
// 
//                zos.closeEntry();
// 
//                // close the InputStream
//                fis.close();
//                 
//            }
// 
//            // close the ZipOutputStream
//            zos.close();
//             
//        }
//        catch (IOException ioe) {
//            System.out.println("Error creating zip file: " + ioe);
//        }
//         
//    }
// 

