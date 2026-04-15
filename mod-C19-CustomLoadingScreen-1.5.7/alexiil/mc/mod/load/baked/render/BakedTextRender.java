// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.render;

import org.lwjgl.opengl.GL11;
import net.minecraft.client.gui.FontRenderer;
import alexiil.mc.mod.load.render.MinecraftDisplayerRenderer;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableObject;

public abstract class BakedTextRender extends BakedRenderPositioned
{
    protected final NodeVariableObject<String> varText;
    protected final IExpressionNode.INodeDouble scale;
    protected final IExpressionNode.INodeDouble x;
    protected final IExpressionNode.INodeDouble y;
    protected final IExpressionNode.INodeLong colour;
    protected final String fontTexture;
    private String _text;
    private double _scale;
    private double _width;
    private long _colour;
    private double _x;
    private double _y;
    
    public BakedTextRender(final NodeVariableObject<String> varText, final NodeVariableDouble varWidth, final NodeVariableDouble varHeight, final IExpressionNode.INodeDouble scale, final IExpressionNode.INodeDouble x, final IExpressionNode.INodeDouble y, final IExpressionNode.INodeLong colour, final String fontTexture) {
        super(varWidth, varHeight);
        this.varText = varText;
        this.scale = scale;
        this.x = x;
        this.y = y;
        this.colour = colour;
        this.fontTexture = fontTexture;
    }
    
    @Override
    public void evaluateVariables(final MinecraftDisplayerRenderer renderer) {
        this._text = this.getText();
        this._scale = this.scale.evaluate();
        final FontRenderer font = renderer.fontRenderer(this.fontTexture);
        this._width = (int)(font.func_78256_a(this._text) * this._scale);
        this.varWidth.value = this._width;
        this.varHeight.value = font.field_78288_b * this._scale;
        this._x = this.x.evaluate();
        this._y = this.y.evaluate();
        this._colour = this.colour.evaluate();
        if ((this._colour & 0xFFFFFFFFFF000000L) == 0x0L) {
            this._colour |= 0xFFFFFFFFFF000000L;
        }
        else if ((this._colour & 0xFFFFFFFFFF000000L) == 0x1000000L) {
            this._colour &= 0xFFFFFFL;
        }
    }
    
    @Override
    public void render(final MinecraftDisplayerRenderer renderer) {
        final FontRenderer font = renderer.fontRenderer(this.fontTexture);
        GL11.glPushMatrix();
        GL11.glTranslated(this._x, this._y, 0.0);
        GL11.glScaled(this._scale, this._scale, this._scale);
        font.func_175065_a(this._text, 0.0f, 0.0f, (int)this._colour, false);
        GL11.glPopMatrix();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public abstract String getText();
    
    @Override
    public String getLocation() {
        return this.fontTexture;
    }
}
