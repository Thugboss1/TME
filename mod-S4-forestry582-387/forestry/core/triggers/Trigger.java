// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.triggers;

import net.minecraft.util.ResourceLocation;
import buildcraft.api.statements.IStatementParameter;
import forestry.core.utils.Translator;
import buildcraft.api.statements.IStatement;
import buildcraft.api.statements.StatementManager;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import buildcraft.api.core.render.ISprite;
import buildcraft.api.statements.ITriggerExternal;

public abstract class Trigger implements ITriggerExternal
{
    private final String uid;
    private final String localization;
    private final String textureName;
    @SideOnly(Side.CLIENT)
    @Nullable
    private ISprite icon;
    
    protected Trigger(final String uid, final String textureName) {
        this(uid, uid, textureName);
    }
    
    protected Trigger(final String uid, final String localization, final String textureName) {
        this.uid = "forestry:" + uid;
        this.localization = localization;
        this.textureName = textureName;
        StatementManager.registerStatement((IStatement)this);
    }
    
    public String getUniqueTag() {
        return this.uid;
    }
    
    public String getDescription() {
        return Translator.translateToLocal("for.trigger." + this.localization);
    }
    
    public IStatementParameter createParameter(final int index) {
        return null;
    }
    
    public int maxParameters() {
        return 0;
    }
    
    public int minParameters() {
        return 0;
    }
    
    @Nullable
    public ISprite getSprite() {
        if (this.icon == null) {
            this.icon = (ISprite)new Sprite(new ResourceLocation("forestry", String.format("textures/gui/triggers/%s.png", this.textureName)));
        }
        return this.icon;
    }
    
    public IStatement rotateLeft() {
        return (IStatement)this;
    }
    
    public IStatement[] getPossible() {
        return new IStatement[0];
    }
}
