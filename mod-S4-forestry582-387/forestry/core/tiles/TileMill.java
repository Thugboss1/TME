// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;

public abstract class TileMill extends TileBase
{
    protected float speed;
    protected int stage;
    public int charge;
    public float progress;
    
    protected TileMill() {
        this.stage = 0;
        this.charge = 0;
        this.speed = 0.01f;
    }
    
    public void updateClientSide() {
        this.update(false);
    }
    
    public void updateServerSide() {
        this.update(true);
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        super.writeData(data);
        data.writeInt(this.charge);
        data.writeFloat(this.speed);
        data.writeInt(this.stage);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readData(final PacketBufferForestry data) throws IOException {
        super.readData(data);
        this.charge = data.readInt();
        this.speed = data.readFloat();
        this.stage = data.readInt();
    }
    
    private void update(final boolean isSimulating) {
        if (this.charge <= 0) {
            if (this.stage > 0) {
                this.progress += this.speed;
            }
            if (this.progress > 0.5) {
                this.stage = 2;
            }
            if (this.progress > 1.0f) {
                this.progress = 0.0f;
                this.stage = 0;
            }
            return;
        }
        this.progress += this.speed;
        if (this.stage <= 0) {
            this.stage = 1;
        }
        if (this.progress > 0.5 && this.stage == 1) {
            this.stage = 2;
            if (this.charge < 7 && isSimulating) {
                ++this.charge;
                this.setNeedsNetworkUpdate();
            }
        }
        if (this.progress > 1.0f) {
            this.progress = 0.0f;
            this.stage = 0;
            if (this.charge >= 7) {
                this.activate();
            }
        }
    }
    
    protected abstract void activate();
}
