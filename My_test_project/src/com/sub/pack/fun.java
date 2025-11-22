package com.sub.pack;
@FunctionalInterface
public interface fun {
	abstract int hello(int a, int b,int c);
    default int hi() {
    	return 1;
    }
}
