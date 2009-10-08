package org.oasisopen.sca.test;

import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.rmi.activation.Activatable;

import org.oasisopen.sca.annotation.Remotable;

@Remotable
public interface Unmappable {
	
	public String operationUnmappable1( FileChannel fc, MappedByteBuffer mbb, Activatable act );

}
