package Phonebook;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.WatchEvent.*;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import static java.nio.file.StandardWatchEventKinds.*;
import java.nio.file.WatchEvent;



public class WatchServiceDemo {
    private Path path = null;
    WatchService watchService;
    public static void main (String[] args) {
        WatchServiceDemo watchservicedemo = new WatchServiceDemo();
        watchservicedemo.initializeService();
        watchservicedemo.monitorDirectory();
    }
    private void initializeService() {
        path = Paths.get("D:/NIO");  // the path to the directory to be monitored
        try {
            watchService = FileSystems.getDefault().newWatchService();
            path.register(watchService, ENTRY_CREATE, ENTRY_DELETE,ENTRY_MODIFY);   // register the watch service for the path
        }

            catch (IOException e) {
                System.out.println("IOException"+ e.getMessage());
            }
        }

        private void monitorDirectory() {
            WatchKey key = null;
            while(true) {  // infinite loop to monitor changes
                try {
                    key = watchService.take(); // get watch key
                    for (WatchEvent event : key.pollEvents()) {
                        Kind kind = event.kind(); // get event kind
                        System.out.println("The event that occurred on " + event.context().toString() + " is " + kind);
                    }
                } catch (InterruptedException e) {
                    System.out.println("InterruptedException: "+e.getMessage());
                }
                boolean reset = key.reset();
                if(!reset)
                    break;
            }

        }


    }

