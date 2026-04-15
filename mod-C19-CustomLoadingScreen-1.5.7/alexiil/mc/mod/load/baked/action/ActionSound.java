// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.baked.action;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.audio.ISound;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import net.minecraft.client.audio.SoundHandler;
import alexiil.mc.mod.load.baked.BakedAction;

public class ActionSound extends BakedAction
{
    public static final SoundHandler sndHandler;
    public final IExpressionNode.INodeObject<String> sound;
    public final IExpressionNode.INodeBoolean repeat;
    private ISound currentSound;
    
    public ActionSound(final IExpressionNode.INodeBoolean conditionStart, final IExpressionNode.INodeBoolean conditionEnd, final IExpressionNode.INodeObject<String> sound, final IExpressionNode.INodeBoolean repeat) {
        super(conditionStart, conditionEnd);
        this.currentSound = null;
        this.sound = sound;
        this.repeat = repeat;
    }
    
    @Override
    protected void start() {
        final ResourceLocation soundLocation = new ResourceLocation((String)this.sound.evaluate());
    }
    
    @Override
    protected void tick() {
        if (!ActionSound.sndHandler.func_147692_c(this.currentSound) && this.repeat.evaluate() && !this.conditionEnd.evaluate()) {
            ActionSound.sndHandler.func_147682_a(this.currentSound);
        }
    }
    
    @Override
    protected void end() {
    }
    
    static {
        sndHandler = Minecraft.func_71410_x().func_147118_V();
    }
}
