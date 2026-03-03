package com.powerweave.instaart.utility;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ThreadPool 
{
	private static int poolSize = 3;
	private static int maxPoolSize = 4;
	private static long keepAliveTime = 60*3;
	private static ThreadPoolExecutor threadPoolExecutor = null;
	private static ThreadPool threadPool = null;
	private static ArrayBlockingQueue<Runnable> queue = new ArrayBlockingQueue<Runnable>(10);
    
    // to implement singleton pattern
    private ThreadPool()
    {
    	threadPoolExecutor = new ThreadPoolExecutor(poolSize, maxPoolSize,keepAliveTime, TimeUnit.SECONDS, queue);
    	queue = new ArrayBlockingQueue<Runnable>(10);
    }
    
    public static synchronized ThreadPool getThreadPoolObject()
    {
    	if(threadPool == null)
    	{
    		threadPool = new ThreadPool();
    	}
    	return threadPool;
    }
 
    public void runTask(Runnable task)
    {       
        threadPoolExecutor.execute(task);
    }
 
    public void shutDown()
    {
    	threadPoolExecutor.shutdown();
    }
    
    public void destoryThreadPoolObject()
    {
    	threadPoolExecutor = null;
    	threadPool = null;
    }
}
