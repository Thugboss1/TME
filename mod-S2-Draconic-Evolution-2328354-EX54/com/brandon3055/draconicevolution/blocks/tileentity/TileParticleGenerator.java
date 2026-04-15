// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.datamanager.ManagedDouble;
import com.brandon3055.brandonscore.lib.datamanager.ManagedInt;
import net.minecraft.util.ITickable;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class TileParticleGenerator extends TileBCBase implements ITickable
{
    public final ManagedInt RED;
    public final ManagedInt GREEN;
    public final ManagedInt BLUE;
    public final ManagedInt ALPHA;
    public final ManagedInt RANDOM_RED;
    public final ManagedInt RANDOM_GREEN;
    public final ManagedInt RANDOM_BLUE;
    public final ManagedInt RANDOM_ALPHA;
    public final ManagedDouble SCALE;
    public final ManagedDouble RANDOM_SCALE;
    public final ManagedDouble MOTION_X;
    public final ManagedDouble MOTION_Y;
    public final ManagedDouble MOTION_Z;
    public final ManagedDouble RANDOM_MOTION_X;
    public final ManagedDouble RANDOM_MOTION_Y;
    public final ManagedDouble RANDOM_MOTION_Z;
    public final ManagedDouble GRAVITY;
    public final ManagedDouble RANDOM_GRAVITY;
    public final ManagedDouble SPAWN_X;
    public final ManagedDouble SPAWN_Y;
    public final ManagedDouble SPAWN_Z;
    public final ManagedDouble RANDOM_SPAWN_X;
    public final ManagedDouble RANDOM_SPAWN_Y;
    public final ManagedDouble RANDOM_SPAWN_Z;
    public final ManagedInt LIFE;
    public final ManagedInt RANDOM_LIFE;
    public final ManagedInt FADE;
    public final ManagedInt RANDOM_FADE;
    public final ManagedInt DELAY;
    public final ManagedInt TYPE;
    public final ManagedBool COLLISION;
    private int tick;
    
    public TileParticleGenerator() {
        this.RED = (ManagedInt)this.register("RED", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().syncViaTile().finish();
        this.GREEN = (ManagedInt)this.register("GREEN", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().syncViaTile().finish();
        this.BLUE = (ManagedInt)this.register("BLUE", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().syncViaTile().finish();
        this.ALPHA = (ManagedInt)this.register("ALPHA", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_RED = (ManagedInt)this.register("RANDOM_RED", (IManagedData)new ManagedInt(255)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_GREEN = (ManagedInt)this.register("RANDOM_GREEN", (IManagedData)new ManagedInt(255)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_BLUE = (ManagedInt)this.register("RANDOM_BLUE", (IManagedData)new ManagedInt(255)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_ALPHA = (ManagedInt)this.register("RANDOM_ALPHA", (IManagedData)new ManagedInt(255)).saveToTile().saveToItem().syncViaTile().finish();
        this.SCALE = (ManagedDouble)this.register("SCALE", (IManagedData)new ManagedDouble(0.0)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_SCALE = (ManagedDouble)this.register("RANDOM_SCALE", (IManagedData)new ManagedDouble(10.0)).saveToTile().saveToItem().syncViaTile().finish();
        this.MOTION_X = (ManagedDouble)this.register("MOTION_X", (IManagedData)new ManagedDouble(-0.1)).saveToTile().saveToItem().syncViaTile().finish();
        this.MOTION_Y = (ManagedDouble)this.register("MOTION_Y", (IManagedData)new ManagedDouble(-0.1)).saveToTile().saveToItem().syncViaTile().finish();
        this.MOTION_Z = (ManagedDouble)this.register("MOTION_Z", (IManagedData)new ManagedDouble(-0.1)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_MOTION_X = (ManagedDouble)this.register("RANDOM_MOTION_X", (IManagedData)new ManagedDouble(0.2)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_MOTION_Y = (ManagedDouble)this.register("RANDOM_MOTION_Y", (IManagedData)new ManagedDouble(0.2)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_MOTION_Z = (ManagedDouble)this.register("RANDOM_MOTION_Z", (IManagedData)new ManagedDouble(0.2)).saveToTile().saveToItem().syncViaTile().finish();
        this.GRAVITY = (ManagedDouble)this.register("GRAVITY", (IManagedData)new ManagedDouble(0.0)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_GRAVITY = (ManagedDouble)this.register("RANDOM_GRAVITY", (IManagedData)new ManagedDouble(0.0)).saveToTile().saveToItem().syncViaTile().finish();
        this.SPAWN_X = (ManagedDouble)this.register("SPAWN_X", (IManagedData)new ManagedDouble(-1.0)).saveToTile().saveToItem().syncViaTile().finish();
        this.SPAWN_Y = (ManagedDouble)this.register("SPAWN_Y", (IManagedData)new ManagedDouble(-1.0)).saveToTile().saveToItem().syncViaTile().finish();
        this.SPAWN_Z = (ManagedDouble)this.register("SPAWN_Z", (IManagedData)new ManagedDouble(-1.0)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_SPAWN_X = (ManagedDouble)this.register("RANDOM_SPAWN_X", (IManagedData)new ManagedDouble(2.0)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_SPAWN_Y = (ManagedDouble)this.register("RANDOM_SPAWN_Y", (IManagedData)new ManagedDouble(2.0)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_SPAWN_Z = (ManagedDouble)this.register("RANDOM_SPAWN_Z", (IManagedData)new ManagedDouble(2.0)).saveToTile().saveToItem().syncViaTile().finish();
        this.LIFE = (ManagedInt)this.register("LIFE", (IManagedData)new ManagedInt(20)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_LIFE = (ManagedInt)this.register("RANDOM_LIFE", (IManagedData)new ManagedInt(20)).saveToTile().saveToItem().syncViaTile().finish();
        this.FADE = (ManagedInt)this.register("FADE", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().syncViaTile().finish();
        this.RANDOM_FADE = (ManagedInt)this.register("RANDOM_FADE", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().syncViaTile().finish();
        this.DELAY = (ManagedInt)this.register("DELAY", (IManagedData)new ManagedInt(40)).saveToTile().saveToItem().syncViaTile().finish();
        this.TYPE = (ManagedInt)this.register("TYPE", (IManagedData)new ManagedInt(0)).saveToTile().saveToItem().syncViaTile().finish();
        this.COLLISION = (ManagedBool)this.register("COLLISION", (IManagedData)new ManagedBool(false)).saveToTile().saveToItem().syncViaTile().finish();
        this.tick = 0;
        this.setShouldRefreshOnBlockChange();
    }
    
    public void func_73660_a() {
        super.update();
    }
}
