package pt.iscte.poo.game;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import objects.GameObject;
import objects.WordIs;
import pt.iscte.poo.utils.Point2D;

public class Room {

    private List<GameObject> objects;	// lista de ImageTiles foi alterada para lista de ObjBuilders p/ usar os metodos
    private String roomName;
    private GameObject player;

    public Room() {
        objects = new ArrayList<>();
    }

    private void setName(String name) {
        roomName = name;
    }

    public String getName() {
        return roomName;
    }

    public void addObject(GameObject obj) {
        obj.setCurrentRoom(this);
        objects.add(obj);
    }

    public List<GameObject> getObjects() {
        return objects;
    }

    public static Room readRoom(File f){
        Room r = new Room();
        r.setName(f.getName());
        try{
            Scanner fileScanner = new Scanner(f);

            String linCol = fileScanner.nextLine();
            String[] tokens = linCol.split(",");
            int numCols = Integer.parseInt(tokens[0]);
            int numLines = Integer.parseInt(tokens[1]);

            for(int i = 0; i <= numLines-1; i++){
                String mapLine = fileScanner.nextLine();
                for(int j = 0; j <= numCols-1; j++){

                    //variaveis auxiliares (não escrever tudo mais que uma vez)
                    Point2D point = new Point2D(j, i);
                    String charAtJ = String.valueOf(mapLine.charAt(j));

                    //Faz chão primeiro
                        r.addObject(GameObject.createTerrain(" ", point));

                    //colocar elementos de decoração depois
                    if(!charAtJ.equals(" "))
                        r.addObject(GameObject.createTerrain(charAtJ, point));
                }
            }
             //linha em branco
            fileScanner.nextLine();

            //linha objetos
            while(fileScanner.hasNext()){
                String objectLine = fileScanner.nextLine();
                String[] objAtributes = objectLine.split(",");
                if(objAtributes[0].equals("baba")){
                    r.addObject(r.player = GameObject.createChar(objAtributes[0], objAtributes));
                } else {
                    r.addObject(GameObject.createObjects(objAtributes[0], objAtributes));
                }
            }

            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.err.println("Erro na abertura do ficheiro");
            return null;
        }
        return r;
    }

    public void defineObjAtributes(){
        for(GameObject obj : objects){
            obj.restoreCommonProperties();
        }
        for(GameObject obj : objects){
            if(obj instanceof WordIs wordIs){
                wordIs.sentenceFormed();
            }
        }
    }

    public void objReactions(){
        List<GameObject> temp = new ArrayList<>(objects);
        for(GameObject obj : temp){
            obj.react();
        }
    }

    public GameObject getPlayer() {
        return player;
    }

}