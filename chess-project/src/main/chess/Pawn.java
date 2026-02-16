package chess;

public class Pawn extends Piece{
	public Pawn(PieceColour pc){
		super(pc, (pc==PieceColour.WHITE)?"♙":"♟");
	}

	@Override
	public boolean isLegitMove(int i0, int j0, int i1, int j1) {
		if (i1<0 || i1 > 7 || j1 < 0 || j1 > 7 || (i1==i0 && j1==j0)){
			return false;
		}
		
		int direction = (this.getColour() == PieceColour.WHITE) ? -1 : 1;
        int startRow = (this.getColour() == PieceColour.WHITE) ? 6 : 1;

		if (j1 == j0) {
            if (i1 == i0 + direction && !Board.hasPiece(i1, j1)) {
                return true;
            }

            if (i0 == startRow && i1 == i0 + (2 * direction) && !Board.hasPiece(i0 + direction, j0) && !Board.hasPiece(i1, j1)) {
                return true;
            }
        }

        if (i1 == i0 + direction && (j1 == j0 + 1 || j1 == j0 - 1)) {
            if (Board.hasPiece(i1, j1) && Board.getPiece(i1, j1).getColour() != this.getColour()) {
                return true;
            }
        }
		return false;
	}
}
