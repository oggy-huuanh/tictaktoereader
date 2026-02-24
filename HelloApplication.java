 public class HelloApplication extends Application {

        @Override
        public void start(Stage stage) {
            SudokuReader sudoku = new SudokuReader("C:\\Users\\Admin\\Downloads\\boards.csv");
            GridPane gridPane = getGridPane(sudoku);
            Label isFull = new Label("Is Full" + String.valueOf(sudoku.IsFull()));
            Label isSolved = new Label("Is solved:" + String.valueOf(sudoku.sudokuSolved()));
            VBox root = new VBox();
            root.getChildren().addAll(gridPane, isFull, isSolved);
            Scene scene = new Scene(root, 500, 550);
            stage.setScene(scene);
            stage.setTitle("SudokuReader");
            stage.show();
        }

        private static GridPane getGridPane(SudokuReader sudoku) {
            GridPane gridPane = new GridPane();
            for (int row = 0; row < 9; row++){
                for (int col = 0; col < 9; col++){
                    TextField textField;
                    if (sudoku.board[row][col] == 0){
                        textField = new TextField("");
                    }
                    else{
                        textField = new TextField(String.valueOf(sudoku.board[row][col]));
                    }
                    gridPane.add(textField, col, row);
                }

            }
            return gridPane;
        }
