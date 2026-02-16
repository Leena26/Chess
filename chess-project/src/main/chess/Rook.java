package chess;

public class Rook extends Piece{
	public Rook(PieceColour pc){
		super(pc, (pc==PieceColour.WHITE)?"♖":"♜");
	}

	public boolean isLegitMove(int i0, int j0, int i1, int j1) {
		if (i1<0 || i1 > 7 || j1 < 0 || j1 > 7 || (i1==i0 && j1==j0)){
			return false;
		}
		if (i0 == i1){
			int step = (j1-j0)/Math.abs(j1-j0);
			for (int i = j0+step; i!=j1; i+=step){
				if (Board.hasPiece(i0, i)){
					return false;
				}
			}
			if (Board.hasPiece(i1, j1) && Board.getPiece(i1, j1).getColour() == this.getColour()){
				return false;
			}
			return true;
		} else if (j0 == j1){
			int step = (i1-i0)/Math.abs(i1-i0);
			for (int i = i0+step; i!=i1; i+=step){
				if (Board.hasPiece(i, j0)){
					return false;
				}
			}
			if (Board.hasPiece(i1, j1) && Board.getPiece(i1, j1).getColour() == this.getColour()){
				return false;
			}
			return true;
		}
		return false;
	}
}
