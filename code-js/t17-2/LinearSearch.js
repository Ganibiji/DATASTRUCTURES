const linearSearch = (arr, target) => arr.indexOf(target);
const linearSearch2 = (arr, target) => (arr.includes(target) ? target : -1);
const linearSearch3 = (arr, target) => arr.includes(target);

const nums = [23, 45, 1, 2, 8, 19, -3, 16, -11, 28];
console.log(linearSearch(nums, 19));
console.log(linearSearch2(nums, 19));
console.log(linearSearch3(nums, 19));
console.log(linearSearch(nums, 100));
console.log(linearSearch3(nums, 100));
