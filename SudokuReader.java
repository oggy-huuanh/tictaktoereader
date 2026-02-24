 public class SudokuReader {

                int[][] board = new int[9][9];
                public int[][] getBoard(){return board;}
                public SudokuReader(String filename){
                    File file = new File(filename);
                    Scanner scanner = null;
                    try{
                        int row = 0;
                        scanner = new Scanner(file);
                        while (scanner.hasNextLine()){
                            String line = scanner.nextLine();
                            String[] splitted = line.split(",");
                            for (int col = 0; col < 9; col++){
                                if (Integer.parseInt(splitted[col]) == 0){
                                    board[row][col] = 0;
                                }
                                else{
                                    board[row][col] = Integer.parseInt(splitted[col]);
                                }
                            }
                            row++;


                        }

                    }
                    catch (FileNotFoundException e){
                        System.out.println("An " + e + " error occurred");
                    }
                    finally{
                        if (scanner != null){
                            scanner.close();
                        }
                    }






                }

                public boolean IsFull(){
                    boolean full = true;
                    for (int r = 0; r < 9; r++) {
                        for (int c = 0; c < 9; c++) {
                            if (board[r][c] == 0){
                                full = false;
                                break;
                            }
                        }
                    }
                    return full;
                }

                public Boolean doneRow(){
                    for (int row = 0; row < 9; row++){
                        boolean[] existance = new boolean[10];
                        for (int col = 0; col < 9; col++){
                            int value = board[row][col];

                            if (value != 0){
                                if (existance[value]){
                                    return false;
                                }
                                existance[value] = true;
                            }
                        }
                    }
                    return true;


                }
                public Boolean doneColumn(){
                    for (int col = 0; col < 9; col++){
                        boolean[] existance = new boolean[10];
                        for (int row = 0; row < 9; row++){
                            int value = board[row][col];

                            if (value != 0){
                                if (existance[value]){
                                    return false;
                                }
                                existance[value] = true;
                            }
                        }
                    }
                    return true;

                }

                public Boolean done3x3(){
                    for (int col = 0; col < 9; col += 3){
                        for (int row = 0; row < 9; row += 3){
                            boolean[] existance = new boolean[10];

                            for (int smallcol = 0; smallcol < 3; smallcol += 1){
                                for (int smallrow = 0; smallrow < 3; smallrow += 1){

                                    int value = board[row + smallrow][col + smallcol];
                                    if (value != 0) {
                                        if (existance[value]) {
                                            return false;
                                        }
                                        existance[value] = true;
                                    }

                                }
                            }
                        }
                    }
                    return true;
                }

                public Boolean sudokuSolved(){
                    return doneRow() && doneColumn() && done3x3() && IsFull();
                }

        }
    }
