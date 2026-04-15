// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.parts;

import java.io.IOException;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.util.AEPartLocation;

public interface IFacadeContainer
{
    boolean addFacade(final IFacadePart p0);
    
    void removeFacade(final IPartHost p0, final AEPartLocation p1);
    
    IFacadePart getFacade(final AEPartLocation p0);
    
    void rotateLeft();
    
    void writeToNBT(final NBTTagCompound p0);
    
    boolean readFromStream(final ByteBuf p0) throws IOException;
    
    void readFromNBT(final NBTTagCompound p0);
    
    void writeToStream(final ByteBuf p0) throws IOException;
    
    boolean isEmpty();
}
