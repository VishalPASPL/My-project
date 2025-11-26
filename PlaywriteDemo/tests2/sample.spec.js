const {test, expect} = require('@playwright/test');

test("my first test", async function({page}){
 //
    expect(25).toBe(25);
})

test("my second test", async function({page}){
 //
 expect(25).toBeLessThan(20);
})

test("my third test", async function({page}){
 //
 expect(25).toBeGreaterThan(20);
})


