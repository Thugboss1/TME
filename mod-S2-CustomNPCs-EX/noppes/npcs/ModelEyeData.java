// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import net.minecraft.entity.Entity;
import noppes.npcs.constants.EnumPacketClient;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Random;

public class ModelEyeData extends ModelPartData
{
    private Random r;
    public boolean glint;
    public int browThickness;
    public int eyePos;
    public int skinColor;
    public int browColor;
    public long blinkStart;
    
    public ModelEyeData() {
        super("eyes");
        this.r = new Random();
        this.glint = true;
        this.browThickness = 4;
        this.eyePos = 1;
        this.skinColor = 11830381;
        this.browColor = 5982516;
        this.blinkStart = 0L;
        this.color = (new Integer[] { 8368696, 16247203, 10526975, 10987431, 10791096, 4210943, 14188339, 11685080, 6724056, 15066419, 8375321, 15892389, 10066329, 5013401, 8339378, 3361970, 6704179, 6717235, 10040115, 16445005, 6085589, 4882687, 55610 })[this.r.nextInt(23)];
    }
    
    @Override
    public NBTTagCompound writeToNBT() {
        final NBTTagCompound compound = super.writeToNBT();
        compound.func_74757_a("Glint", this.glint);
        compound.func_74768_a("SkinColor", this.skinColor);
        compound.func_74768_a("BrowColor", this.browColor);
        compound.func_74768_a("PositionY", this.eyePos);
        compound.func_74768_a("BrowThickness", this.browThickness);
        return compound;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
        if (compound.func_82582_d()) {
            return;
        }
        super.readFromNBT(compound);
        this.glint = compound.func_74767_n("Glint");
        this.skinColor = compound.func_74762_e("SkinColor");
        this.browColor = compound.func_74762_e("BrowColor");
        this.eyePos = compound.func_74762_e("PositionY");
        this.browThickness = compound.func_74762_e("BrowThickness");
    }
    
    public boolean isEnabled() {
        return this.type >= 0;
    }
    
    public void update(final EntityNPCInterface npc) {
        if (!this.isEnabled() || !npc.func_70089_S() || !npc.func_70613_aW()) {
            return;
        }
        if (this.blinkStart < 0L) {
            ++this.blinkStart;
        }
        else if (this.blinkStart == 0L) {
            if (this.r.nextInt(140) == 1) {
                this.blinkStart = System.currentTimeMillis();
                if (npc != null) {
                    Server.sendAssociatedData((Entity)npc, EnumPacketClient.EYE_BLINK, npc.func_145782_y());
                }
            }
        }
        else if (System.currentTimeMillis() - this.blinkStart > 300L) {
            this.blinkStart = -20L;
        }
    }
}
