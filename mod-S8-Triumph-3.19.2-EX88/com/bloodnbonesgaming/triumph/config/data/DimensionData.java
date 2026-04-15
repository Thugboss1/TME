// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import com.bloodnbonesgaming.triumph.Triumph;
import net.minecraft.world.DimensionType;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/dataObjects/DimensionData", classExplaination = "These are the functions which can be called on an DimensionData object.")
public class DimensionData
{
    private DimensionType type;
    private Integer dimensionID;
    
    public DimensionType buildDimensionType() {
        return this.type;
    }
    
    @ScriptMethodDocumentation(args = "String", usage = "dimension type", notes = "Sets the dimension type. Vanilla options are \"overworld\", \"the_nether\", \"the_end\"")
    public void setDimensionType(final String type) {
        final DimensionType dType = DimensionType.func_193417_a(type);
        if (dType != null) {
            this.type = dType;
        }
        else {
            Triumph.instance.getLog().error((Object)(type + " is not a valid dimension type!"));
        }
    }
    
    @ScriptMethodDocumentation(args = "int", usage = "dimension id", notes = "Sets the dimension id.")
    public void setDimensionID(final int id) {
        this.dimensionID = id;
    }
}
