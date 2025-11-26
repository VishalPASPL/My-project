const {test, expect} = require('@playwright/test');

test.skip("my first test", async function({page}){
 //
 expect("Username2").toContain("Username");
})

test.only("my second test", async function({page}){
 //
 expect("Vishal Patil").toContain("Vishal1");
})

test("my third test", async function({page}){
 //
 expect("vishal").toContain("vishal");
})

