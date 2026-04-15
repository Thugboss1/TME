// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.triggers;

import buildcraft.api.statements.IStatementContainer;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import buildcraft.api.statements.IStatementParameter;
import net.minecraft.util.ResourceLocation;
import buildcraft.api.core.render.ISprite;
import buildcraft.api.statements.IStatement;
import buildcraft.api.statements.StatementManager;
import binnie.core.AbstractMod;
import binnie.core.BinnieCore;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import forestry.core.triggers.Sprite;
import buildcraft.api.statements.IActionExternal;

class BinnieAction implements IActionExternal
{
    private static int incrementalID;
    public static BinnieAction actionPauseProcess;
    public static BinnieAction actionCancelTask;
    private final String desc;
    @Nullable
    @SideOnly(Side.CLIENT)
    private Sprite icon;
    private final String tag;
    private final String modID;
    private final String iconFile;
    private int id;
    
    BinnieAction(final String desc, final String tag, final String iconFile) {
        this(desc, tag, BinnieCore.getInstance(), iconFile);
    }
    
    private BinnieAction(final String desc, final String tag, final AbstractMod mod, final String iconFile) {
        this.id = BinnieAction.incrementalID++;
        this.tag = tag;
        StatementManager.registerStatement((IStatement)this);
        this.modID = mod.getModId();
        this.iconFile = iconFile;
        this.desc = desc;
    }
    
    public String getDescription() {
        return this.desc;
    }
    
    public String getUniqueTag() {
        return this.tag;
    }
    
    @SideOnly(Side.CLIENT)
    public ISprite getSprite() {
        if (this.icon == null) {
            this.icon = new Sprite(new ResourceLocation(this.modID, String.format("textures/items/%s.png", this.iconFile)));
        }
        return (ISprite)this.icon;
    }
    
    public int maxParameters() {
        return 0;
    }
    
    public int minParameters() {
        return 0;
    }
    
    public IStatementParameter createParameter(final int index) {
        return null;
    }
    
    public IStatement rotateLeft() {
        return (IStatement)this;
    }
    
    public void actionActivate(final TileEntity target, final EnumFacing side, final IStatementContainer source, final IStatementParameter[] parameters) {
    }
    
    public IStatement[] getPossible() {
        return new IStatement[0];
    }
    
    static {
        BinnieAction.incrementalID = 800;
    }
}
