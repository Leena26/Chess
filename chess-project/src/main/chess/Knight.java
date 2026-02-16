package chess;

public class Knight extends Piece{
 	public Knight(PieceColour pc){
		super(pc, (pc==PieceColour.WHITE)? "♘":"♞");
	}

	@Override
	public boolean isLegitMove(int i0, int j0, int i1, int j1) {
		if (i1<0 || i1 > 7 || j1 < 0 || j1 > 7 || (i1==i0 && j1==j0)){
			return false;
		}
		if((Math.abs(i1-i0)==2 && Math.abs(j1-j0)==1)||(Math.abs(j1-j0)==2 && Math.abs(i1-i0)==1)){
			if (Board.hasPiece(i1, j1) && Board.getPiece(i1, j1).getColour() == this.getColour()){
				return false;
			}
			return true;
		}
		return false;
	}
}
