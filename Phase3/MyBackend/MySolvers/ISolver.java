package Phase3.MyBackend.MySolvers;

import static Phase3.Data3D.MyData.depth;
import static Phase3.Data3D.MyData.height;
import static Phase3.Data3D.MyData.width;

import Phase3.MyBackend.Container;

public interface ISolver {
    
    Container c =new Container(width,height,depth);
    
    boolean solve();
    
}
