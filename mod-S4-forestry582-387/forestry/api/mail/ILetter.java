// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.mail;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.api.core.INbtWritable;
import net.minecraft.inventory.IInventory;

public interface ILetter extends IInventory, INbtWritable
{
    NonNullList<ItemStack> getPostage();
    
    void setProcessed(final boolean p0);
    
    boolean isProcessed();
    
    boolean isMailable();
    
    void setSender(final IMailAddress p0);
    
    IMailAddress getSender();
    
    boolean hasRecipient();
    
    void setRecipient(@Nullable final IMailAddress p0);
    
    @Nullable
    IMailAddress getRecipient();
    
    String getRecipientString();
    
    void setText(final String p0);
    
    String getText();
    
    void addTooltip(final List<String> p0);
    
    boolean isPostPaid();
    
    int requiredPostage();
    
    void invalidatePostage();
    
    NonNullList<ItemStack> getAttachments();
    
    void addAttachment(final ItemStack p0);
    
    void addAttachments(final NonNullList<ItemStack> p0);
    
    int countAttachments();
    
    void addStamps(final ItemStack p0);
}
