const {test, expect} = require('@playwright/test');

// test.skip("my first test", async function({page}){
//  //
// })

// test.skip("my second test", async function({page}){
//  //
// })

// test.skip("my third test", async function({page}){
//  //
// })

// test.skip("my fourth test", async function({page}){
//  //
//  expect("Username2").toContain("Username");
//  expect(true).toBeTruthy();
// })

// test.skip("my fifth test", async function({page}){
//  //
//  expect("Vishal Patil").toContain("Vishal1");
//     expect(false).toBeFalsy();
// })

// test.skip("my sixth test", async function({page}){
//  //
//  expect("vishal").toContain("vishal");
// })

// test.skip("my seventh test", async function({page}){
//  //
//     expect(25).toBe(25);
// })

// test.skip("my eighth test", async function({page}){
//  //
//  expect(25).toBeLessThan(20);
// })

// test.skip("my ninth test", async function({page}){
//  //
//  expect(25).toBeGreaterThan(20);
// })

test("my tenth test", async function({page}){
 //
 expect("vishal patil".includes("vishal")).toBeTruthy();
})