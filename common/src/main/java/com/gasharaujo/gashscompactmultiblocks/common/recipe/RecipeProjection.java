package com.gasharaujo.gashscompactmultiblocks.common.recipe;

/**
 * Projecao/filtro de receita (slot da grade 3x3).
 * Aceita itens e fluidos. A face de entrada/saida eh configuravel.
 * Default: tudo entra por cima (face cima) e sai por baixo (face baixo).
 */
public class RecipeProjection {
    public static final int FACE_TOP = 0;
    public static final int FACE_BOTTOM = 1;
    public static final int FACE_NORTH = 2;
    public static final int FACE_SOUTH = 3;
    public static final int FACE_WEST = 4;
    public static final int FACE_EAST = 5;

    private String id; // id da projecao / receita
    private boolean isFluid;
    private String itemId;   // se item
    private String fluidId;  // se fluido
    private int count;
    private int inputFace = FACE_TOP;
    private int outputFace = FACE_BOTTOM;
    private boolean input = true;  // true = entra, false = sai

    public RecipeProjection() {}

    public RecipeProjection(String id, boolean isFluid, String itemId, String fluidId, int count) {
        this.id = id;
        this.isFluid = isFluid;
        this.itemId = itemId;
        this.fluidId = fluidId;
        this.count = count;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public boolean isFluid() { return isFluid; }
    public void setFluid(boolean fluid) { isFluid = fluid; }
    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }
    public String getFluidId() { return fluidId; }
    public void setFluidId(String fluidId) { this.fluidId = fluidId; }
    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }
    public int getInputFace() { return inputFace; }
    public void setInputFace(int inputFace) { this.inputFace = inputFace; }
    public int getOutputFace() { return outputFace; }
    public void setOutputFace(int outputFace) { this.outputFace = outputFace; }
    public boolean isInput() { return input; }
    public void setInput(boolean input) { this.input = input; }

    /** Botao direito no item/fluido altera a face de entrada/saida. Cicla as 6 faces. */
    public void cycleFace() {
        if (input) {
            inputFace = (inputFace + 1) % 6;
        } else {
            outputFace = (outputFace + 1) % 6;
        }
    }

    public void toggleInOut() {
        input = !input;
    }
}
